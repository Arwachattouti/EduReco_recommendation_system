package projet_ressource.systemerec.dao;

import projet_ressource.systemerec.modele.Role;
import projet_ressource.systemerec.modele.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurDAO {
    private Connection conn;
    public UtilisateurDAO(Connection conn) {
        this.conn = conn;
    }

    public Utilisateur verifierConnexion(String email, String mdp) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE email = ? AND mdp = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, mdp);  // Attention : Le mot de passe doit être hashé en vrai application
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getString("mdp"),
                        Role.valueOf(rs.getString("role"))
                );
            }
            return null;
        }
    }
    public boolean ajouterUtilisateur(Utilisateur u) throws SQLException {
        // Vérification si l'email existe déjà
        String checkSql = "SELECT COUNT(*) FROM utilisateur WHERE email = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, u.getEmail());
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return false; // Email déjà utilisé
            }
        }
        // Insertion du nouvel utilisateur
        String sql = "INSERT INTO utilisateur(nom, email, mdp, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMdp()); // À améliorer plus tard avec hashage
            ps.setString(4, u.getRole().name());
            ps.executeUpdate();
        }
        return true; // Inscription réussie
    }

    public boolean emailExiste(String email) {
        String query = "SELECT * FROM utilisateur WHERE email = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // si un résultat existe => email trouvé

        } catch (SQLException e) {
            e.printStackTrace();
            return false; // ou tu peux relancer une exception personnalisée
        }
    }
    public void mettreAJourUtilisateur(Utilisateur utilisateur) throws SQLException {
        String sql = "UPDATE utilisateurs SET nom = ?, email = ?, role = ?, mdp = ?WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getEmail());
            stmt.setString(3, utilisateur.getRole().name()); // Si 'role' est un enum
            stmt.setString(4, utilisateur.getMdp());
           // stmt.setString(5, utilisateur.getImagePath());
            stmt.setInt(5, utilisateur.getId());

            stmt.executeUpdate();
        }
    }

    // Méthode pour obtenir le nom de l'enseignant via l'ID
    public String getNomEnseignant(int enseignantId) throws SQLException {
        String query = "SELECT nom FROM utilisateur WHERE id = ? AND role = 'ENSEIGNANT'";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, enseignantId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("nom");
            } else {
                return "Inconnu";
            }
        }
    }

    public Utilisateur getUtilisateurParId(int id) {
        Utilisateur utilisateur = null;
        String sql = "SELECT * FROM utilisateur WHERE id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                utilisateur = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getString("mdp"),
                        Role.valueOf(rs.getString("role"))
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return utilisateur;
    }

}

