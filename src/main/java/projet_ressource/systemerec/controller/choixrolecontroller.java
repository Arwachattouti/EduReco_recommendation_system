package projet_ressource.systemerec.controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;
import projet_ressource.systemerec.modele.Role;
import projet_ressource.systemerec.modele.Utilisateur;

import java.io.IOException;

public class choixrolecontroller {

    private Utilisateur utilisateur;
    private Role roleSelectionne;
    @FXML
    private Button etudiantButton;
    @FXML
    private Button enseignantButton;
    @FXML
    private void btnEtudiant() {
        this.roleSelectionne = Role.ETUDIANT;
        chargerVueLogin();
    }
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
    @FXML
    private void btnEnseignant() {
        this.roleSelectionne = Role.ENSEIGNANT;
        chargerVueLogin();
    }
    private void chargerVueLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/login.fxml"));
            Parent root = loader.load();
            // Passer le rôle au contrôleur de connexion
            authcontroller loginController = loader.getController();
            loginController.setRole(roleSelectionne);
            Stage stage = (Stage) etudiantButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Connexion - " + roleSelectionne);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void hoverButtonEnter(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 10px 20px; -fx-background-radius: 15px;");
    }

    @FXML
    private void hoverButtonExit(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 10px 20px; -fx-background-radius: 15px;");
    }
}