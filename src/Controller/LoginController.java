package Controller;

import Crud.UtilisateurDAO;
import Model.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @FXML
    public void seConnecter() {

        String username = usernameField.getText();
        String password = passwordField.getText();

        Utilisateur utilisateur = utilisateurDAO.seConnecter(username, password);

        if (utilisateur == null) {
            messageLabel.setText("Username ou mot de passe incorrect.");
            return;
        }

        if (utilisateur.getStatut() != null &&
                utilisateur.getStatut().equalsIgnoreCase("INACTIF")) {

            messageLabel.setText("Compte inactif. Accès refusé.");
            return;
        }

        messageLabel.setText("Bienvenue " + utilisateur.getRole());

        try {
            FXMLLoader loader;

            if (utilisateur.getRole().equalsIgnoreCase("ADMIN")) {

                loader = new FXMLLoader(
                        getClass().getResource("/View/Login/Admin.fxml")
                );

            } else if (utilisateur.getRole().equalsIgnoreCase("ETUDIANT")) {

                loader = new FXMLLoader(
                        getClass().getResource("/View/Login/Etudiant.fxml")
                );

            } else if (utilisateur.getRole().equalsIgnoreCase("ENSEIGNANT")) {

                loader = new FXMLLoader(
                        getClass().getResource("/View/Login/Enseignant.fxml")
                );

            } else {
                messageLabel.setText("Rôle utilisateur inconnu.");
                return;
            }

            Parent root = loader.load();

            if (utilisateur.getRole().equalsIgnoreCase("ETUDIANT")) {
                EtudiantController controller = loader.getController();
                controller.setUtilisateur(utilisateur);
            }

            if (utilisateur.getRole().equalsIgnoreCase("ENSEIGNANT")) {
                EnseignantController controller = loader.getController();
                controller.setUtilisateur(utilisateur);
            }

            Scene scene = new Scene(root);

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setText("Erreur lors du chargement de l'interface.");
        }
    }
}