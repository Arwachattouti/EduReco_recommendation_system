package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.UtilisateurDAO;
import projet_ressource.systemerec.modele.Utilisateur;

import java.sql.Connection;
import java.sql.SQLException;
public class UtilisateurController {
    private static UtilisateurDAO utilisateurDAO;
    public UtilisateurController(Connection conn) {
        this.utilisateurDAO = new UtilisateurDAO (conn);
    }
    public String getNomEnseignant(int enseignantId) throws SQLException {
        return utilisateurDAO.getNomEnseignant(enseignantId);
    }
    public boolean inscrireUtilisateur(Utilisateur utilisateur) throws SQLException {
        return utilisateurDAO.ajouterUtilisateur(utilisateur);
    }
    public Utilisateur login(String email, String motDePasse) throws SQLException {
        return utilisateurDAO.verifierConnexion(email, motDePasse);
    }
    public boolean emailExiste(String email) {
        return utilisateurDAO.emailExiste(email);
    }
}