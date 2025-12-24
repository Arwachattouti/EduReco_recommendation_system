package projet_ressource.systemerec.controller;

import org.apache.mahout.cf.taste.impl.model.GenericDataModel;
import org.apache.mahout.cf.taste.impl.model.GenericPreference;
import org.apache.mahout.cf.taste.impl.model.GenericUserPreferenceArray;
import org.apache.mahout.cf.taste.impl.common.FastByIDMap;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.model.PreferenceArray;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.Recommender;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.recommender.GenericItemBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.LogLikelihoodSimilarity;
import org.apache.mahout.cf.taste.similarity.ItemSimilarity;
import org.apache.mahout.cf.taste.common.TasteException;

import projet_ressource.systemerec.dao.InteractionDAO;
import projet_ressource.systemerec.dao.RessourceDAO;
import projet_ressource.systemerec.modele.Interaction;
import projet_ressource.systemerec.modele.Ressource;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
public class RecommandationService {
    private InteractionDAO interactionDAO;
    private RessourceDAO ressourceDAO ;

    public RecommandationService(Connection conn) {
        this.interactionDAO = new InteractionDAO(conn);
        this.ressourceDAO=new RessourceDAO(conn);
    }
    // Créer un modèle de données à partir des interactions
    public DataModel createDataModel(List<Interaction> interactions) {
        FastByIDMap<PreferenceArray> userData = new FastByIDMap<>();
        Map<Long, List<GenericPreference>> tempMap = new HashMap<>();
        for (Interaction i : interactions) {
            long userID = (long) i.getUtilisateur().getId();
            long itemID =  (long)i.getRessource().getId();
            float rating = i.getNote();
            tempMap.computeIfAbsent(userID, k -> new ArrayList<>())
                    .add(new GenericPreference(userID, itemID, rating));
        }
        System.out.println("Nombre total d'interactions chargées : " + interactions.size());
        for (Map.Entry<Long, List<GenericPreference>> entry : tempMap.entrySet()) {
            List<GenericPreference> prefs = entry.getValue();
            PreferenceArray array = new GenericUserPreferenceArray(prefs);
            userData.put(entry.getKey(), array);
        }
        return new GenericDataModel(userData);
    }
    public List<Ressource> getUserBasedRecommendations(int userId, int nbRecommendations) {
        try {
            System.out.println("Début de la génération des recommandations USER-BASED...");

            List<Interaction> interactions = interactionDAO.getToutesInteractions();
            System.out.println("Interactions récupérées : " + interactions.size());

            if (interactions.isEmpty()) {
                System.out.println("Aucune interaction trouvée dans la base de données.");
                return Collections.emptyList();
            }

            DataModel model = createDataModel(interactions);
            System.out.println("Modèle de données créé avec succès.");

            UserSimilarity similarity = new PearsonCorrelationSimilarity(model);
            System.out.println("Similarité utilisateur calculée.");

            UserNeighborhood neighborhood = new NearestNUserNeighborhood(2, similarity, model);
            System.out.println("Voisinage utilisateur établi.");
            long[] neighbors = neighborhood.getUserNeighborhood(userId);
            System.out.println("Voisins trouvés pour l'utilisateur " + userId + " : " + Arrays.toString(neighbors));
            Recommender recommender = new GenericUserBasedRecommender(model, neighborhood, similarity);
            System.out.println("Recommandateur USER-BASED créé.");

            List<RecommendedItem> recommandations = recommender.recommend((long) userId, nbRecommendations);
            System.out.println("Recommandations générées : " + recommandations.size());

            if (recommandations.isEmpty()) {
                System.out.println("Aucune recommandation générée pour l'utilisateur " + userId);
            }
            // Récupérer les informations de la ressource (titre, description)
            List<Ressource> ressources = new ArrayList<>();
            for (RecommendedItem item : recommandations) {
                long itemId = item.getItemID();
                Ressource ressource = ressourceDAO.getRessourceParId(itemId);
                if (ressource != null) {
                    ressources.add(ressource);
                }
            }
            // Afficher les recommandations avec titre et description
            ressources.forEach(r ->
                    System.out.println("Recommandation : Ressource ID " + r.getId() + " Titre : " + r.getTitre() + " Description : " + r.getDescription())
            );
            return ressources;
        } catch (TasteException | SQLException e) {
            System.err.println("Erreur lors de la génération des recommandations (user-based) : " + e.getMessage());
            e.printStackTrace();
        }
        return Collections.emptyList();
    }
    public List<Ressource> getItemBasedRecommendations(int userId, int nbRecommendations) {
        try {
            System.out.println("Début de la génération des recommandations ITEM-BASED...");
            List<Interaction> interactions = interactionDAO.getToutesInteractions();
            System.out.println("Interactions récupérées : " + interactions.size());
            if (interactions.isEmpty()) {
                System.out.println("Aucune interaction trouvée dans la base de données.");
                return Collections.emptyList();
            }
            DataModel model = createDataModel(interactions);
            System.out.println("Modèle de données créé avec succès.");
            ItemSimilarity similarity = new PearsonCorrelationSimilarity(model);
            System.out.println("Similarité article calculée.");
            Recommender recommender = new GenericItemBasedRecommender(model, similarity);
            System.out.println("Recommandateur ITEM-BASED créé.");

            List<RecommendedItem> recommandations = recommender.recommend((long) userId, nbRecommendations);
            System.out.println("Recommandations générées : " + recommandations.size());

            if (recommandations.isEmpty()) {
                System.out.println("Aucune recommandation générée pour l'utilisateur " + userId);
            }

            // Récupérer les informations de la ressource (titre, description)
            List<Ressource> ressources = new ArrayList<>();
            for (RecommendedItem item : recommandations) {
                long itemId = item.getItemID();
                Ressource ressource = ressourceDAO.getRessourceParId(itemId);
                if (ressource != null) {
                    ressources.add(ressource);
                }
            }

            // Afficher les recommandations avec titre et description
            ressources.forEach(r ->
                    System.out.println("Recommandation : Ressource ID " + r.getId() + " Titre : " + r.getTitre() + " Description : " + r.getDescription())
            );

            return ressources;

        } catch (TasteException | SQLException e) {
            System.err.println("Erreur lors de la génération des recommandations (item-based) : " + e.getMessage());
            e.printStackTrace();
        }
        return Collections.emptyList();
    }

}


