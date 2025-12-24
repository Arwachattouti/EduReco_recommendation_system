package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.dao.UtilisateurDAO;
import projet_ressource.systemerec.modele.Role;
import projet_ressource.systemerec.modele.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProfilController implements Initializable {

    @FXML
    private ImageView imageView;

    @FXML
    private Label nomField;

    @FXML
    private Label emailField;

    @FXML
    private Label roleField;

    @FXML
    private Label mdpField;

    private UtilisateurDAO utilisateurDAO;
    private Utilisateur utilisateurConnecte;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Connection conn = Configuration.getConnection();
            utilisateurDAO = new UtilisateurDAO(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private int etudiantId;
    public void setEtudiantId(int etudiantId) {
        this.etudiantId = etudiantId;
    }

    public void setUtilisateurConnecte(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;
        afficherInformationsUtilisateur();
    }

    private void afficherInformationsUtilisateur() {
        if (utilisateurConnecte != null) {
            nomField.setText(utilisateurConnecte.getNom());
            emailField.setText(utilisateurConnecte.getEmail());
            roleField.setText(utilisateurConnecte.getRole().name());
            mdpField.setText("********"); // Ne jamais afficher le vrai mot de passe
        } else {
            System.out.println("Utilisateur non trouvé.");
        }
    }

    @FXML
    private void handleSave() {
        // Désactivé si les champs sont en lecture seule
        System.out.println("Les champs sont en lecture seule. Enregistrement désactivé.");
    }

    @FXML
    private void handleCancel() {
        afficherInformationsUtilisateur();
    }

    // Méthodes de navigation si besoin
    private void allerTableauDeBord() {
        System.out.println("Navigation : Tableau de bord");
    }

    private void allerMesRessources() {
        System.out.println("Navigation : Mes ressources");
    }

    private void allerExplorer() {
        System.out.println("Navigation : Explorer les ressources");
    }

    private void afficherDetailsRessource() {
        System.out.println("Navigation : Détail d'une ressource");
    }

    private void ouvrirParametres() {
        System.out.println("Navigation : Paramètres");
    }

    private void seDeconnecter() {
        System.out.println("Action : Déconnexion");
    }
}
