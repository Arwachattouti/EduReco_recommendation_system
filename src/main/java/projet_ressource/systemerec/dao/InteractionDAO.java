package projet_ressource.systemerec.dao;
import projet_ressource.systemerec.modele.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class InteractionDAO {
    private Connection conn;

    public InteractionDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Interaction> getToutesInteractions() throws SQLException {
        String sql = "SELECT * FROM interaction";
        List<Interaction> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(extraireInteraction(rs));
            }
        }
        return list;
    }

    private Interaction extraireInteraction(ResultSet rs) throws SQLException {
        try {
            int idUtilisateur = rs.getInt("id_utilisateur");
            int idRessource = rs.getInt("id_ressource");

            UtilisateurDAO utilisateurDAO = new UtilisateurDAO(conn);
            RessourceDAO ressourceDAO = new RessourceDAO(conn);

            Utilisateur utilisateur = utilisateurDAO.getUtilisateurParId(idUtilisateur);
            if (utilisateur == null) {
                throw new SQLException("Utilisateur non trouvé pour ID : " + idUtilisateur);
            }
            Ressource ressource = ressourceDAO.getRessourceParId(idRessource);
            if (ressource == null) {
                throw new SQLException("Ressource non trouvée pour ID : " + idRessource);
            }

            return new Interaction(
                    rs.getInt("id"),
                    rs.getInt("note"),
                    utilisateur,              // objet Utilisateur
                    ressource,                // objet Ressource
                    rs.getDate("dateConsultation")
            );
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'extraction d'une interaction. Détails : " + e.getMessage());
            e.printStackTrace();
            throw e; // inutile de refaire un nouveau SQLException ici
        }
    }


    public void ajouterInteraction(Interaction i) throws SQLException {
        String sql = "INSERT INTO interaction(note, utilisateur_id, ressource_id, dateConsultation) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, i.getNote());
            ps.setInt(2, i.getUtilisateur().getId());
            ps.setInt(3, i.getRessource().getId());
            ps.setDate(4, new java.sql.Date(i.getDateConsultation().getTime()));
            ps.executeUpdate();
        }
    }

    public int getNbEvaluations(int idEnseignant) throws SQLException {
        String sql = "SELECT COUNT(*) FROM interaction " +
                "JOIN ressource ON interaction.id_ressource = ressource.id " +
                "WHERE ressource.id_utilisateur = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // Ajouter le paramètre pour filtrer par enseignant
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Retourner le nombre total de ressources pour l'enseignant
            }
        }
        return 0;
    }

    public double getMoyenneEvaluations(int idEnseignant) throws SQLException {
        String sql = "SELECT AVG(note) FROM interaction " +
                "JOIN ressource ON interaction.id_ressource = ressource.id " +
                "WHERE ressource.id_utilisateur = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // Ajouter le paramètre pour filtrer par enseignant
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1); // Retourner le nombre total de ressources pour l'enseignant
            }
        }
        return 0.0;
    }

    public int getInteractionsParUtilisateur(int id) throws SQLException {
        String sql = "SELECT count(*) FROM interaction WHERE id_utilisateur = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // récupérer la valeur du count(*)
            }
        }
        return 0; // si aucun résultat
    }

}
