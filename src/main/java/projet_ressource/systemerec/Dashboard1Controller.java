package projet_ressource.systemerec;
import projet_ressource.systemerec.controller.*;

import projet_ressource.systemerec.dao.Configuration;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class Dashboard1Controller {
    private int enseignantId ;
    private Connection connection;
    @FXML
    private StackPane contentArea;

    public void setEnseignantId(int id) {
        this.enseignantId = id;
    }
    public void initialize() {
        try {
            connection = Configuration.getConnection();
            statistiques();
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void statistiques() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Enseignantstatistiques.fxml"));
        Parent fxml = loader.load();
        EnseignantStatistiquesController statistiquesController = loader.getController();
        statistiquesController.setConnection(connection);
        statistiquesController.setEnseignantId(enseignantId);
        contentArea.getChildren().setAll(fxml);
    }
    @FXML
    public void ressources() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Enseignantressources.fxml"));
        Parent fxml = loader.load();
        EnseignantRessourcesController ressourcesController = loader.getController();
        ressourcesController.setEnseignantId(enseignantId);
        contentArea.getChildren().setAll(fxml);
    }

    // Méthode pour afficher la modération
    @FXML
    public void moderation() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Enseignantmoderation.fxml"));
        Parent fxml = loader.load();

        // Passer l'ID à la vue de modération
        EnseignantModerationController moderationController = loader.getController();
        moderationController.setEnseignantId(enseignantId);

        contentArea.getChildren().setAll(fxml);
    }
    // ⚙ Méthode pour "Paramètres"
    @FXML
    public void Profil() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("profil.fxml"));
        Parent fxml = loader.load();
        contentArea.getChildren().setAll(fxml);
    }
    // Méthode de déconnexion
    @FXML
    public void deconnexion() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("choixrole.fxml"));
        Parent root = loader.load();
        // On récupère la fenêtre actuelle et on la remplace par le login
        Stage stage = (Stage) contentArea.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
