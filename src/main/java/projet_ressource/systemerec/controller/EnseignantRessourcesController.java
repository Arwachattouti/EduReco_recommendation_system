package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.modele.Ressource;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class EnseignantRessourcesController implements Initializable {

    @FXML private TableView<Ressource> ressourceTable;
    @FXML private TableColumn<Ressource, String> colTitre;
    @FXML private TableColumn<Ressource, String> colCategorie;
    @FXML private TableColumn<Ressource, String> colDifficulte;
    @FXML private TableColumn<Ressource, String> colDescription;
    @FXML private TableColumn<Ressource, String> colMotsCles;
    @FXML private TableColumn<Ressource, String> colLien;
    @FXML private TableColumn<Ressource, String> colDateSoumise;
    @FXML private TableColumn<Ressource, String> colDate;
    @FXML private TableColumn<Ressource, String> colStatut;
    @FXML private TableColumn<Ressource, Double> colNote;
    @FXML private TableColumn<Ressource, Integer> colVues;

    @FXML private TextField titreField;
    @FXML private TextField descriptionField;
    @FXML private TextField categorieField;
    @FXML private TextField motsClesField;
    @FXML private ComboBox<String> difficulteCombo;

    private File selectedFile;
    private RessourceController ressourceController;
    private Ressource selectedRessource;
    private int enseignantId;
    public void setEnseignantId(int id) {
        this.enseignantId = id;
        try {
            chargerRessources();
        } catch (SQLException e) {
            showErrorAlert("Erreur lors du chargement des ressources : " + e.getMessage());
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Connection conn = Configuration.getConnection();
            this.ressourceController = new RessourceController(conn);
            difficulteCombo.setItems(FXCollections.observableArrayList("Débutant", "Intermédiaire", "Avancé"));
            configurerColonnes();
            ressourceTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    fillFormWithSelectedRessource(newSelection);
                }
            });
        } catch (Exception e) {
            showErrorAlert("Erreur lors de l'initialisation : " + e.getMessage());
        }
    }
    public void chargerRessources() throws SQLException {
        List<Ressource> liste = ressourceController.afficherSesRessources(enseignantId);
        ObservableList<Ressource> ressources = FXCollections.observableArrayList(liste);
        ressourceTable.setItems(ressources);
    }

    private void configurerColonnes() {
        colTitre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitre()));
        colCategorie.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCategorie()));
        colDifficulte.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDifficulte()));
        colDescription.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));
        colMotsCles.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMotCle()));
        colLien.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLien()));
        colStatut.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatut()));
        colDateSoumise.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getDateSoumise())));
        colDate.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getDatePublication())));
        colNote.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getMoyennedesnotes()).asObject());
        colVues.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getNbvues()).asObject());
    }

    private void fillFormWithSelectedRessource(Ressource ressource) {
        this.selectedRessource = ressource;
        titreField.setText(ressource.getTitre());
        categorieField.setText(ressource.getCategorie());
        difficulteCombo.setValue(ressource.getDifficulte());
        descriptionField.setText(ressource.getDescription());
        motsClesField.setText(ressource.getMotCle());
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAjouterFichier() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choisir un fichier PDF");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers PDF", "*.pdf"));
        selectedFile = fileChooser.showOpenDialog(null);
    }

    @FXML
    private void handleAjouter() {
        if (!champsValides()) {
            showErrorAlert("Tous les champs doivent être remplis !");
            return;
        }
        Ressource nouvelleRessource = new Ressource(
                categorieField.getText(),
                difficulteCombo.getValue(),
                titreField.getText(),
                descriptionField.getText(),
                motsClesField.getText(),
                selectedFile != null ? selectedFile.getAbsolutePath() : "",
                java.sql.Date.valueOf(LocalDate.now()),
                java.sql.Date.valueOf(LocalDate.of(1970, 1, 1)),
                "En attente",
                enseignantId
        );
        try {
            ressourceController.addRessource(nouvelleRessource, enseignantId);
            chargerRessources();
            viderChamps();
        } catch (SQLException e) {
            showErrorAlert("Erreur lors de l'ajout de la ressource : " + e.getMessage());
        }
    }

    @FXML
    private void handleModifier() {
        Ressource ressourceToSave = selectedRessource != null ? selectedRessource : ressourceTable.getSelectionModel().getSelectedItem();
        if (ressourceToSave == null) {
            showErrorAlert("Aucune ressource sélectionnée !");
            return;
        }
        if (!champsValides()) {
            showErrorAlert("Tous les champs doivent être remplis !");
            return;
        }
        ressourceToSave.setTitre(titreField.getText());
        ressourceToSave.setCategorie(categorieField.getText());
        ressourceToSave.setDifficulte(difficulteCombo.getValue());
        ressourceToSave.setDescription(descriptionField.getText());
        ressourceToSave.setMotCle(motsClesField.getText());
        ressourceToSave.setLien(selectedFile != null ? selectedFile.getAbsolutePath() : ressourceToSave.getLien());
        try {
            if (selectedRessource == null) {
                ressourceController.addRessource(ressourceToSave, enseignantId);
            } else {
                ressourceController.updateRessource(ressourceToSave);
            }
            chargerRessources();
            viderChamps();
        } catch (SQLException e) {
            showErrorAlert("Erreur lors de l'enregistrement des ressources : " + e.getMessage());
        }
    }

    @FXML
    private void handleSupprimer() throws SQLException {
        Ressource ressource = ressourceTable.getSelectionModel().getSelectedItem();
        if (ressource == null) {
            showErrorAlert("Aucune ressource sélectionnée pour la suppression !");
            return;
        }
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmation de Suppression");
        confirmationAlert.setHeaderText("Êtes-vous sûr de vouloir supprimer cette ressource ?");
        confirmationAlert.setContentText("Cette action est irréversible.");
        Optional<ButtonType> result = confirmationAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            ressourceController.deleteRessource(ressource.getId());
            chargerRessources();
            viderChamps();
        }
    }

    @FXML
    private void handleViderChamps() {
        viderChamps();}

    private void viderChamps() {
        titreField.clear();
        categorieField.clear();
        difficulteCombo.setValue(null);
        descriptionField.clear();
        motsClesField.clear();
        selectedFile = null;
        selectedRessource = null;
    }

    private boolean champsValides() {
        return !titreField.getText().isEmpty() &&
                !categorieField.getText().isEmpty() &&
                difficulteCombo.getValue() != null &&
                !descriptionField.getText().isEmpty() &&
                !motsClesField.getText().isEmpty();
    }
}




