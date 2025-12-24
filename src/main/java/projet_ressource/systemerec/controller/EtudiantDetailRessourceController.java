package projet_ressource.systemerec.controller;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import projet_ressource.systemerec.dao.Configuration;
import projet_ressource.systemerec.dao.RessourceDAO;
import projet_ressource.systemerec.modele.Ressource;
import java.io.*;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class EtudiantDetailRessourceController implements Initializable {


        @FXML private Label difficulteLabel;
        @FXML private Label noteLabel;
        @FXML private Label titreField;
        @FXML private Label descriptionField;
        @FXML private TextField commentaireField;
        @FXML private Button downloadButton;
        @FXML private Button favorisButton;
        @FXML private Button noterButton;

        private Ressource ressource;
        private RessourceDAO ressourceDAO;

        @Override
        public void initialize(URL location, ResourceBundle resources) {
            try {
                Connection conn = Configuration.getConnection();
                ressourceDAO = new RessourceDAO(conn);

                // Boutons
                noterButton.setOnAction(e -> handleNote());
                downloadButton.setOnAction(e -> handleDownload());
                favorisButton.setOnAction(e -> handleAddToFavorites());

                noteLabel.setText("⭐ 0/5");
                commentaireField.setPromptText("Votre commentaire ici...");

            } catch (Exception e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Erreur", "Connexion échouée à la base de données.");
            }
        }

        public void setRessource(Ressource ressource) {
            this.ressource = ressource;
            remplirInterfaceDepuisRessource();
        }

        private void remplirInterfaceDepuisRessource() {
            if (ressource != null) {
                difficulteLabel.setText(ressource.getDifficulte());
                noteLabel.setText("⭐ " + ressource.getMoyennedesnotes() + "/5");
                titreField.setText(ressource.getTitre());
                descriptionField.setText(ressource.getDescription());
            }
        }

        @FXML
        private void handleDownload() {
            if (ressource == null || ressource.getLien() == null) {
                showAlert(Alert.AlertType.ERROR, "Erreur", "Aucun document à télécharger.");
                return;
            }

            FileChooser fileChooser = new FileChooser();
            fileChooser.setInitialFileName(ressource.getTitre() + ".pdf");
            File destination = fileChooser.showSaveDialog(null);

            if (destination != null) {
                try (InputStream inputStream = new FileInputStream(ressource.getLien());
                     OutputStream outputStream = new FileOutputStream(destination)) {

                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                    }

                    showAlert(Alert.AlertType.INFORMATION, "Téléchargement", "Le fichier a été téléchargé avec succès.");
                } catch (IOException e) {
                    showAlert(Alert.AlertType.ERROR, "Erreur", "Échec du téléchargement : " + e.getMessage());
                }
            }
        }

        @FXML
        private void handleAddToFavorites() {
            showAlert(Alert.AlertType.INFORMATION, "Favoris", "Ressource ajoutée aux favoris !");
        }

        @FXML
        private void handleNote() {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Noter la ressource");
            dialog.setHeaderText("Entrez une note entre 1 et 5");
            dialog.setContentText("Note :");

            dialog.showAndWait().ifPresent(noteStr -> {
                try {
                    int note = Integer.parseInt(noteStr);
                    if (note < 1 || note > 5) throw new NumberFormatException();

                    double nouvelleMoyenne = (ressource.getMoyennedesnotes() + note) / 2.0;
                    ressource.setMoyennedesnotes(nouvelleMoyenne);
                    noteLabel.setText("⭐ " + nouvelleMoyenne + "/5");

                    ressourceDAO.updateRessource(ressource);

                } catch (NumberFormatException e) {
                    showAlert(Alert.AlertType.WARNING, "Entrée invalide", "La note doit être un nombre entre 1 et 5.");
                } catch (SQLException e) {
                    showAlert(Alert.AlertType.ERROR, "Erreur SQL", "Échec de la mise à jour : " + e.getMessage());
                }
            });
        }

        @FXML
        private void handleCommentaire() {
            String commentaire = commentaireField.getText();
            if (commentaire == null || commentaire.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Commentaire vide", "Veuillez entrer un commentaire.");
            } else {
                System.out.println("Commentaire : " + commentaire); // À remplacer par enregistrement réel
                commentaireField.clear();
                showAlert(Alert.AlertType.INFORMATION, "Merci", "Commentaire envoyé.");
            }
        }

        private void showAlert(Alert.AlertType type, String titre, String message) {
            Alert alert = new Alert(type);
            alert.setTitle(titre);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        }
    }






