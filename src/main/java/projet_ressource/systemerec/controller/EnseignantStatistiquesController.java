package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

import java.sql.Connection;
import java.sql.SQLException;

public class EnseignantStatistiquesController {

    @FXML private Label nbRessourcesLabel;
    @FXML private Label nbEvaluationsLabel;
    @FXML private Label noteMoyenneLabel;
    @FXML private Label nbRessourcesEnAttenteLabel;
    @FXML private Label topViewedResourceLabel;
    @FXML private Label topRatedResourceLabel;
    private RessourceDAO ressourceDAO;
    private UtilisateurDAO utilisateurDAO;
    private InteractionDAO interactionDAO;
    private Connection conn;
    private int enseignantId;


    public EnseignantStatistiquesController() {
        // Obligatoire pour FXMLLoader
    }

    // Méthode pour passer la connexion après chargement
    public void setConnection(Connection conn) {
        this.conn = conn;
        if (this.conn == null) {
            showError("Connexion à la base de données échouée !");
            return;
        }
        this.ressourceDAO = new RessourceDAO(conn);
        this.utilisateurDAO = new UtilisateurDAO(conn);
        this.interactionDAO = new InteractionDAO(conn);
        System.out.println("Connexion établie avec succès !");
    }



    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }



    public void setEnseignantId(int id) {
        this.enseignantId = id;
        if (this.conn != null) {
            loadStatistiques(enseignantId);
        }
    }

    @FXML
    private void initialize() {
    }

    private void loadStatistiques(int enseignantId) {
        if (utilisateurDAO == null || ressourceDAO == null || interactionDAO == null) {
            showError("Connexion non initialisée !");
            return;
        }

        int nbEvaluations = 0;
        double noteMoyenne = 0.0;
        int nbRessources = 0;
        int nbRessourcesEnAttente = 0;
        String topViewedResourceTitle = null;
        String topRatedResourceTitle = null;


        try {
            nbRessources = ressourceDAO.getTotalRessources(enseignantId);
        } catch (SQLException e) {
            showError("Erreur lors du chargement des ressources.");
            e.printStackTrace();
        }

        try {
            nbRessourcesEnAttente = ressourceDAO.getRessourcesEnAttente(enseignantId);
        } catch (SQLException e) {
            showError("Erreur lors du chargement des ressources en attente.");
            e.printStackTrace();
        }

        try {
            topViewedResourceTitle = ressourceDAO.getTopViewedResourceTitle(enseignantId);
        } catch (SQLException e) {
            showError("Erreur lors du chargement de la ressource la plus vue.");
            e.printStackTrace();
        }

        try {
            topRatedResourceTitle = ressourceDAO.getTopRatedResourceTitle(enseignantId);
        } catch (SQLException e) {
            showError("Erreur lors du chargement de la ressource la mieux notée.");
            e.printStackTrace();
        }
        try {
            nbEvaluations = interactionDAO.getNbEvaluations(enseignantId);
            noteMoyenne = interactionDAO.getMoyenneEvaluations(enseignantId);
        } catch (SQLException e) {
            showError("Erreur lors du chargement des évaluations.");
            e.printStackTrace();
        }
        nbRessourcesLabel.setText(String.valueOf(nbRessources));
        nbEvaluationsLabel.setText(String.valueOf(nbEvaluations));
        noteMoyenneLabel.setText(String.format("%.2f", noteMoyenne));
        nbRessourcesEnAttenteLabel.setText(String.valueOf(nbRessourcesEnAttente));
        topViewedResourceLabel.setText(topViewedResourceTitle != null ? topViewedResourceTitle : "Aucune");
        topRatedResourceLabel.setText(topRatedResourceTitle != null ? topRatedResourceTitle : "Aucune");
    }


}
