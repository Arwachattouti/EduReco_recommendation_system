package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.modele.Ressource;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;

public class EnseignantModerationController {

    @FXML private TableView<Ressource> modererTable;
    @FXML private TableColumn<Ressource, String> colTitre;
    @FXML private TableColumn<Ressource, String> colSoumisPar;
    @FXML private TableColumn<Ressource, String> colDateSoumise;
    @FXML private TableColumn<Ressource, String> colStatut;
    @FXML private TableColumn<Ressource, Void> colActions;
    @FXML private VBox detailsVBox;
    @FXML private Label labelTitre;
    @FXML private Label labelCategorie;
    @FXML private Label labelDifficulte;
    @FXML private Label labelDescription;
    @FXML private Label labelMotCle;
    @FXML private Pane rootPane; // le pane principal de ta page
    private boolean isClickOnButton = false;
    private RessourceController ressourceController;
    private UtilisateurController utilisateurController;
    private int enseignantId;
    public void setEnseignantId(int id) {
        this.enseignantId = id;
        try {
            chargerRessources();
        } catch (SQLException e) {
            showErrorAlert("Erreur lors du chargement des ressources : " + e.getMessage());
        }
    }
    public void initialize() {
        try {
            Connection conn = Configuration.getConnection();
            ressourceController = new RessourceController(conn);
            utilisateurController = new UtilisateurController(conn);
            setupTable();
            chargerRessources();
            detailsVBox.setVisible(false);
            setupClickOutside();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void chargerRessources() throws SQLException {
        List<Ressource> liste = ressourceController.modererRessources(enseignantId);
        ObservableList<Ressource> ressources = FXCollections.observableArrayList(liste);
        modererTable.setItems(ressources);
    }
    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void setupTable() {
        colTitre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitre()));
        colSoumisPar.setCellValueFactory(data -> {
            try {
                String enseignantNom = utilisateurController.getNomEnseignant(data.getValue().getId_utilisateur());
                return new SimpleStringProperty(enseignantNom);
            } catch (SQLException e) {
                e.printStackTrace();
                return new SimpleStringProperty("Inconnu");
            }
        });
        colDateSoumise.setCellValueFactory(data -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            return new SimpleStringProperty(sdf.format(data.getValue().getDateSoumise()));
        });
        colStatut.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatut()));
        colActions.setCellFactory(param -> new TableCell<>() {
            private final Button btnAccepter = new Button("✔ Accepter");
            private final Button btnRefuser = new Button("✖ Refuser");
            private final Button btnVoir = new Button("👁 Voir");
            {
                btnAccepter.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
                btnRefuser.setStyle("-fx-background-color: #F44336; -fx-text-fill: white;");
                btnVoir.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
                btnAccepter.setOnAction(event -> {
                    Ressource r = getTableView().getItems().get(getIndex());
                    try {
                        ressourceController.validerRessource(r.getId());
                        chargerRessources();
                        detailsVBox.setVisible(false); // Cacher les détails après action
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                });
                btnRefuser.setOnAction(event -> {
                    Ressource r = getTableView().getItems().get(getIndex());
                    try {
                        ressourceController.refuserRessource(r.getId());
                        chargerRessources();
                        detailsVBox.setVisible(false); // Cacher les détails après action
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                });
                btnVoir.setOnAction(event -> {
                    Ressource r = getTableView().getItems().get(getIndex());
                    afficherDetails(r);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox actions = new HBox(10, btnVoir, btnAccepter, btnRefuser);
                    setGraphic(actions);
                }
            }
        });
    }
    private void afficherDetails(Ressource ressource) {
        if (ressource != null) {
            labelTitre.setText("Titre : " + ressource.getTitre());
            labelCategorie.setText("Catégorie : " + ressource.getCategorie());
            labelDifficulte.setText("Difficulté : " + ressource.getDifficulte());
            labelDescription.setText("Description : " + ressource.getDescription());
            labelMotCle.setText("Mot Clé : " + ressource.getMotCle());
          //  labelLien.setText("Lien : " + ressource.getLien());
            detailsVBox.setVisible(true);
        }
    }
    private void setupClickOutside() {
        rootPane.setOnMouseClicked(event -> {
            if (!isClickOnButton) {
                detailsVBox.setVisible(false);
            }
            isClickOnButton = false; // Réinitialiser à chaque clic
        });
    }
}


