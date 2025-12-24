package projet_ressource.systemerec.controller;
import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.dao.RessourceDAO;
import projet_ressource.systemerec.modele.Ressource;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.*;
import java.util.stream.Collectors;

public class EtudiantRessourceController implements Initializable {

    @FXML
    private VBox categoriesBox;
    @FXML
    private CheckBox cbFacile, cbIntermediaire, cbDifficile;
    @FXML
    private TextField searchField;
    @FXML
    private ListView<Ressource> ressourcesList;

    private RessourceDAO ressourceDAO;
    private List<Ressource> allRessources;
    private Map<String, CheckBox> categoryCheckBoxes = new HashMap<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Connection conn = Configuration.getConnection();
            ressourceDAO = new RessourceDAO(conn);
            allRessources = ressourceDAO.getAllRessources();

            chargerCategoriesDynamiquement();
            setupListeners();
            afficherRessources(filtrerRessources());

            configurerCellulesAvecBouton();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void chargerCategoriesDynamiquement() {
        Set<String> categories = allRessources.stream()
                .map(Ressource::getCategorie)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        for (String cat : categories) {
            CheckBox cb = new CheckBox(cat);
            cb.setOnAction(e -> afficherRessources(filtrerRessources()));
            categoriesBox.getChildren().add(cb);
            categoryCheckBoxes.put(cat, cb);
        }
    }

    private void setupListeners() {
        searchField.textProperty().addListener((obs, oldText, newText) -> afficherRessources(filtrerRessources()));
        cbFacile.setOnAction(e -> afficherRessources(filtrerRessources()));
        cbIntermediaire.setOnAction(e -> afficherRessources(filtrerRessources()));
        cbDifficile.setOnAction(e -> afficherRessources(filtrerRessources()));
    }

    private List<Ressource> filtrerRessources() {
        String search = searchField.getText().toLowerCase().trim();

        Set<String> selectedCats = categoryCheckBoxes.entrySet().stream()
                .filter(e -> e.getValue().isSelected())
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        Set<String> niveaux = new HashSet<>();
        if (cbFacile.isSelected()) niveaux.add("Facile");
        if (cbIntermediaire.isSelected()) niveaux.add("Intermédiaire");
        if (cbDifficile.isSelected()) niveaux.add("Difficile");

        return allRessources.stream()
                .filter(r -> selectedCats.isEmpty() || selectedCats.contains(r.getCategorie()))
                .filter(r -> niveaux.isEmpty() || niveaux.contains(r.getDifficulte()))
                .filter(r -> r.getTitre().toLowerCase().contains(search) || r.getMotCle().toLowerCase().contains(search))
                .collect(Collectors.toList());
    }

    private void afficherRessources(List<Ressource> ressources) {
        ressourcesList.setItems(FXCollections.observableArrayList(ressources));
    }

    // 🧩 Personnalisation de la ListView pour afficher les boutons "Voir"
    private void configurerCellulesAvecBouton() {
        ressourcesList.setCellFactory(list -> new ListCell<>() {
            private final Button btnVoir = new Button("👁 Voir");
            private final Label label = new Label();
            private final HBox hbox = new HBox(10, label, btnVoir);

            {
                btnVoir.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
                btnVoir.setOnAction(event -> {
                    Ressource r = getItem();
                    if (r != null) afficherDetails(r);
                });
            }

            @Override
            protected void updateItem(Ressource ressource, boolean empty) {
                super.updateItem(ressource, empty);
                if (empty || ressource == null) {
                    setGraphic(null);
                } else {
                    label.setText(ressource.getTitre() + " (" + ressource.getCategorie() + ", " + ressource.getDifficulte() + ")");
                    setGraphic(hbox);
                }
            }
        });
    }

    private void afficherDetails(Ressource ressource) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/projet_ressource/systemerec/etudiantdetailressource.fxml"));
            Parent root = loader.load();
            EtudiantDetailRessourceController controller = loader.getController();
            controller.setRessource(ressource);

            Stage stage = new Stage();
            stage.setTitle("Détails de la ressource");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
