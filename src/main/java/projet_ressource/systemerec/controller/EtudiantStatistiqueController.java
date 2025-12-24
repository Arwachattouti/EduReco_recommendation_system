package projet_ressource.systemerec.controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;
import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.modele.Ressource;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
public class EtudiantStatistiqueController implements Initializable {
    @FXML
    private Label ressourcesConsulteesLabel;

    @FXML
    private Label totalRessourcesLabel;
    @FXML private TableView<Ressource> recommendationTable;
    private RecommandationService recommandationService;
    @FXML private TableColumn<Ressource, String> titreColumn;
    @FXML private TableColumn<Ressource, String> descriptionColumn;

    private StatistiqueController  statistiquesController;
    private int etudiantId;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            Connection conn = Configuration.getConnection();
            if (conn != null) {
                this.recommandationService = new RecommandationService(conn);
                this.statistiquesController = new StatistiqueController(conn);
                configureTable();
                // NE PAS appeler chargerStatistiques() ici
                // NE PAS appeler showRecommendations() ici
            } else {
                showAlert("Erreur de connexion", "Impossible de se connecter à la base de données.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Connexion échouée.");
        }
    }

    public void setEtudiantId(int etudiantId) {
        this.etudiantId = etudiantId;
        showRecommendations(etudiantId);
        chargerStatistiques();
    }

    private void configureTable() {
        titreColumn.setCellValueFactory(new PropertyValueFactory<>("titre"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        TableColumn<Ressource, Void> actionColumn = new TableColumn<>("Action");

        Callback<TableColumn<Ressource, Void>, TableCell<Ressource, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<Ressource, Void> call(final TableColumn<Ressource, Void> param) {
                return new TableCell<>() {
                    private final Button btn = new Button("Voir");

                    {
                        btn.setOnAction((ActionEvent event) -> {
                            Ressource ressource = getTableView().getItems().get(getIndex());
                            showDetails(ressource);
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
            }
        };

        actionColumn.setCellFactory(cellFactory);
        recommendationTable.getColumns().add(actionColumn);
    }

    private void showDetails(Ressource ressource) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/etudiantdetailressource.fxml"));
            Parent root = loader.load();

            EtudiantDetailRessourceController controller = loader.getController();
            controller.setRessource(ressource);  // Passer la ressource au contrôleur
            Stage stage = new Stage();
            stage.setTitle("Détails de la Ressource");
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public void showRecommendations(int userId) {
        // List<Ressource> recommendedResources = recommandationService.getUserBasedRecommendations(userId, 5);  // Exemple avec 5 recommandations
        List<Ressource> recommendedResources = recommandationService.getItemBasedRecommendations(userId, 5);  // Exemple avec 5 recommandations
        ObservableList<Ressource> resourceList = FXCollections.observableArrayList(recommendedResources);
        recommendationTable.setItems(resourceList);
    }

    private void chargerStatistiques() {
        try {
            // Convertir les Strings en int
            int consultees = statistiquesController.afficherRessourcesConsultees(etudiantId);
            int total = statistiquesController.afficherStatistiquesPerso();
            ressourcesConsulteesLabel.setText(String.valueOf(consultees));
            totalRessourcesLabel.setText(String.valueOf(total));
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            e.printStackTrace();  // Gérer l'erreur si la conversion échoue
        }
    }
}







