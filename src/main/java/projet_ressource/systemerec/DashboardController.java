package projet_ressource.systemerec;
import projet_ressource.systemerec.controller.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;
public class DashboardController {
    private int etudiantId ; // Exemple d'ID fictif
    @FXML
    private StackPane contentArea;
    public void setEtudiantId(int id) {
        this.etudiantId = id;
    }

    // Méthode d'initialisation
    public void initialize() {
        try {
            Ressources();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // 📁 Méthode pour "Mes Ressources"
    @FXML
    public void Ressources() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("etudiantstatistique.fxml"));
        Parent fxml = loader.load();
        EtudiantStatistiqueController controller = loader.getController();
        controller.setEtudiantId(etudiantId);
        contentArea.getChildren().setAll(fxml);
    }

    // 🔍 Méthode pour "Explorer les Ressources"
    @FXML
    public void Explorer() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("etudiantressource.fxml"));
        Parent fxml = loader.load();
        EtudiantRessourceController  controller = loader.getController();
        contentArea.getChildren().setAll(fxml);
    }
    // ⚙ Méthode pour "Paramètres"
    @FXML
    public void Profil() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("profil.fxml"));
        Parent fxml = loader.load();
        ProfilController controller = loader.getController();
        controller.setEtudiantId(etudiantId);
        contentArea.getChildren().setAll(fxml);
    }

    // 🔒 Méthode pour "Déconnexion"
    @FXML
    public void Deconnexion() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("choixrole.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) contentArea.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}