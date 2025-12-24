package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.Dashboard1Controller;
import projet_ressource.systemerec.DashboardController;
import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.modele.Role;
import projet_ressource.systemerec.modele.Utilisateur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class authcontroller {
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField; // Correction ici
    @FXML
    private TextField nomField;
    private Role role;
    private UtilisateurController utilisateurcontroller;


    public void initialize() {
        try {
            Connection conn = Configuration.getConnection();
            this.utilisateurcontroller= new UtilisateurController(conn);

        } catch (Exception e) {
            showError("Erreur lors de l'initialisation : " + e.getMessage());
        }
    }
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void hoverButtonEnter(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #8577ff; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-radius: 20px; -fx-cursor: hand;");
    }

    @FXML
    private void hoverButtonExit(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #6c63ff; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-radius: 20px; -fx-cursor: hand;");
    }
    @FXML
    private void handleInscription() throws SQLException{
        String nom = nomField.getText();
        String email = emailField.getText();
        String mdp = passwordField.getText();

        if (nom.isEmpty() || email.isEmpty() || mdp.isEmpty()) {
            afficherAlerte("Champs vides", "Veuillez remplir tous les champs.");
            return;
        }

        Utilisateur nouvelUtilisateur = new Utilisateur(nom, email, mdp, Role.ETUDIANT);
        nouvelUtilisateur.setRole(role);

        boolean success = utilisateurcontroller.inscrireUtilisateur(nouvelUtilisateur);

        if (success) {
            afficherInformation("Succès", "Inscription réussie en tant que " + role + "!");
            retournerConnexionAvecRole();
        } else {
            afficherAlerte("Échec", "Inscription échouée. Email peut-être déjà utilisé.");
        }
    }
    private void retournerConnexionAvecRole() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/login.fxml"));
            Parent root = loader.load();

            // Passer le rôle au contrôleur de connexion
            authcontroller loginController = loader.getController();
            loginController.setRole(this.role);

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Connexion - " + role);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            afficherAlerte("Erreur", "Impossible de charger la page de connexion.");
        }
    }
    public void setRole(Role role) {
        this.role = role;
    }
    @FXML
    private void handleConnexion() throws SQLException {
        String email = emailField.getText();
        String mdp = passwordField.getText(); // Correction ici
        if (email.isEmpty() || mdp.isEmpty()) {
            afficherAlerte("Champs vides", "Veuillez remplir tous les champs.");
            return;
        }
        Utilisateur utilisateur = utilisateurcontroller.login(email, mdp);
        if (utilisateur != null) {
            System.out.println("Connexion réussie : " + utilisateur.getNom());
            chargerVueSelonRole(utilisateur);
        } else {
            afficherAlerte("Échec de connexion", "Email ou mot de passe incorrect.");
        }
    }
    private void chargerVueSelonRole(Utilisateur utilisateur) {
        try {
            String fxmlPath = "";
            String title = "";
            FXMLLoader loader = null;
            switch (utilisateur.getRole()) {
                case ENSEIGNANT:
                    fxmlPath = "/projet_ressource/systemerec/dashboard1.fxml";
                    title = "Espace Enseignant";
                    loader = new FXMLLoader(getClass().getResource(fxmlPath));
                    Parent root1 = loader.load();
                    Dashboard1Controller controller1 = loader.getController();
                    controller1.setEnseignantId(utilisateur.getId());
                    controller1.statistiques();
                    Stage stage1 = (Stage) emailField.getScene().getWindow();
                    stage1.setScene(new Scene(root1));
                    stage1.setTitle(title);
                    stage1.show();
                    break;
                case ETUDIANT:
                    fxmlPath = "/projet_ressource/systemerec/dashboard.fxml";
                    title = "Espace Étudiant";
                    loader = new FXMLLoader(getClass().getResource(fxmlPath));
                    Parent root2 = loader.load();
                    DashboardController controller2 = loader.getController();
                    controller2.setEtudiantId(utilisateur.getId());
                    controller2.Ressources();
                    Stage stage2 = (Stage) emailField.getScene().getWindow();
                    stage2.setScene(new Scene(root2));
                    stage2.setTitle(title);
                    stage2.show();
                    break;
                default:
                    afficherAlerte("Erreur", "Rôle non reconnu.");
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
            afficherAlerte("Erreur", "Impossible de charger l'interface.");
        }
    }

    @FXML
    private void goToLogin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            afficherAlerte("Erreur", "Impossible de charger la page de connexion.");
        }
    }

    @FXML
    private void goToSignup(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/inscrire.fxml"));
            Parent root = loader.load();
            authcontroller authController = loader.getController();
            authController.setRole(this.role);
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Inscription - " + (role != null ? role : ""));
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            afficherAlerte("Erreur", "Impossible de charger la page d'inscription.");
        }
    }


    private void afficherAlerte(String titre, String contenu) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(contenu);
        alert.showAndWait();
    }

    private void afficherInformation(String titre, String contenu) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(contenu);
        alert.showAndWait();
    }

    @FXML
    private void goToResetPassword() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/mdp.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Réinitialisation du mot de passe");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleReset() {
        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showError("Veuillez entrer votre email.");
            return;
        }
        if (utilisateurcontroller.emailExiste(email)) {
            System.out.println("Email trouvé. Envoi du lien de réinitialisation à : " + email);
            afficherInformation("Succès", "Un lien de réinitialisation a été envoyé à votre email.");
        } else {
            showError("Aucun compte n'est associé à cet email.");
        }
    }


}
