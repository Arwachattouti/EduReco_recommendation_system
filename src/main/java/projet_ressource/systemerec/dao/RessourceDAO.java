package projet_ressource.systemerec.dao;
import projet_ressource.systemerec.modele.Ressource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class RessourceDAO {
    private Connection conn;
    public RessourceDAO(Connection conn) {
        this.conn = conn;
    }

    public Ressource getRessourceParId(long id) {
        Ressource ressource = null;
        String sql = "SELECT * FROM ressource WHERE id = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            // Paramètre : id de la ressource
            pst.setLong(1, id);

            // Exécution de la requête
            try (ResultSet rs = pst.executeQuery()) {
                // Si des résultats sont trouvés, on les récupère
                if (rs.next()) {
                    ressource = extraireRessource(rs);
                }
            } catch (SQLException e) {
                System.err.println("Erreur lors de l'exécution de la requête : " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la préparation de la requête : " + e.getMessage());
            e.printStackTrace();
        }

        return ressource;
    }

    private Ressource extraireRessource(ResultSet rs) throws SQLException {
        try {
            return new Ressource(
                    rs.getInt("id"),
                    rs.getString("categorie"),
                    rs.getString("difficulte"),
                    rs.getString("titre"),
                    rs.getString("description"),
                    rs.getString("motCle"),
                    rs.getDate("datePublication"),
                    rs.getDate("dateSoumise"),
                    rs.getString("statut"),
                    rs.getInt("id_utilisateur"),
                    rs.getString("lien"),
                    rs.getDouble("moyennedesnotes"),
                    rs.getInt("nbvues")
            );
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'extraction d'une ressource. Détails : " + e.getMessage());
            e.printStackTrace();
            throw new SQLException("Erreur lors de l'extraction de la ressource", e);
        }
    }
    public int getRessourcesEnAttente(int idEnseignant) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ressource WHERE statut = 'en attente' and id_utilisateur = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // Ajouter le paramètre pour filtrer par enseignant
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Retourner le nombre de ressources en attente pour l'enseignant
            }
        }
        return 0; // Retourner 0 si aucune ressource n'est trouvée
    }
    // 3. Retourne le titre de la ressource la plus vue
    public String getTopViewedResourceTitle(int idEnseignant) throws SQLException {
        Ressource topViewedResource = getTopViewedResource(idEnseignant);
        return topViewedResource != null ? topViewedResource.getTitre() : null;
    }

    // 4. Retourne le titre de la ressource avec la meilleure moyenne
    public String getTopRatedResourceTitle(int idEnseignant) throws SQLException {
        Ressource topRatedResource = getTopRatedResource(idEnseignant);
        return topRatedResource != null ? topRatedResource.getTitre() : null;
    }
    // 6. Retourne la ressource avec la meilleure moyenne
    public Ressource getTopRatedResource(int idEnseignant) throws SQLException {
        String sql = "SELECT * FROM ressource where id_utilisateur = ? ORDER BY moyennedesnotes DESC LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // 1. mettre l'id
            ResultSet rs = ps.executeQuery(); // 2. exécuter ensuite
            if (rs.next()) {
                return extraireRessource(rs);
            }
        }
        return null;
    }
    public Ressource getTopViewedResource(int idEnseignant) throws SQLException {
        String sql = "SELECT * FROM ressource WHERE id_utilisateur = ? ORDER BY nbvues DESC LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // 1. mettre l'id
            ResultSet rs = ps.executeQuery(); // 2. exécuter ensuite
            if (rs.next()) {
                return extraireRessource(rs);
            }
        }
        return null;
    }
    // Retourner le nombre total de ressources
    public int getTotalRessources(int idEnseignant) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ressource WHERE id_utilisateur = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant); // Ajouter le paramètre pour filtrer par enseignant
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Retourner le nombre total de ressources pour l'enseignant
            }
        }
        return 0; // Retourner 0 si aucune ressource n'est trouvée
    }
    public List<Ressource> getRessourcesParEnseignant(int idE) throws SQLException {
        String sql = "SELECT * FROM ressource WHERE id_utilisateur = ?";
        List<Ressource> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idE);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(extraireRessource(rs));
            }
        }
        return list;
    }
    public int nbRessources() throws SQLException {
        String sql = "SELECT COUNT(*) FROM ressource";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Récupère le nombre total de ressources
            }
        }
        return 0; // Si aucun résultat
    }

    public void addRessource(Ressource ressource, int idUtilisateur) throws SQLException {
        String query = "INSERT INTO ressource (titre, description, categorie, motCle, difficulte, dateSoumise, datePublication, statut, lien, id_utilisateur) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, ressource.getTitre());
            stmt.setString(2, ressource.getDescription());
            stmt.setString(3, ressource.getCategorie());
            stmt.setString(4, ressource.getMotCle());
            stmt.setString(5, ressource.getDifficulte());
            // Date de soumission
            if (ressource.getDateSoumise() != null) {
                stmt.setDate(6, new Date(ressource.getDateSoumise().getTime()));
            } else {
                stmt.setNull(6, Types.DATE);
            }
            // Date de publication
            if (ressource.getDatePublication() != null) {
                stmt.setDate(7, new Date(ressource.getDatePublication().getTime()));
            } else {
                stmt.setNull(7, Types.DATE);
            }
            stmt.setString(8, ressource.getStatut());
            stmt.setString(9, ressource.getLien());
            stmt.setInt(10, idUtilisateur);
            stmt.executeUpdate();
        }
    }
    public void updateRessource(Ressource ressource) throws SQLException {
        String query = "UPDATE ressource SET titre = ?, categorie = ?, difficulte = ?, description = ?, motCle = ?, lien = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, ressource.getTitre());
            stmt.setString(2, ressource.getCategorie());
            stmt.setString(3, ressource.getDifficulte());
            stmt.setString(4, ressource.getDescription());
            stmt.setString(5, ressource.getMotCle());
            stmt.setString(6, ressource.getLien());
            stmt.setInt(7, ressource.getId()); // Correction ici
            stmt.executeUpdate();
        }
    }
    public void deleteRessource(int id) throws SQLException {
        String query = "DELETE FROM ressource WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    public List<Ressource> getRessourcesNonModereesPar(int idEnseignant) throws SQLException {
        String sql = "SELECT * FROM ressource WHERE id_utilisateur = ? AND statut = 'en attente'";
        List<Ressource> list = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idEnseignant);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(extraireRessource(rs));
            }
        }
        return list;
    }
    public void refuserRessource(int id) throws SQLException {
        String sql = "UPDATE ressource SET statut = 'refusée' WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    public void validerRessource(int id) throws SQLException {
        String sql = "UPDATE ressource SET statut ='Publié' WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    public List<Ressource> getAllRessources() throws SQLException {
        String sql = "SELECT * FROM ressource";
        List<Ressource> list = new ArrayList<>();
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(extraireRessource(rs));
            }
        }
        return list;
    }
}


