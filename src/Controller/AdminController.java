package Controller;

import Crud.*;
import Model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.sql.Date;
import Crud.NoteDAO;
import Crud.EnseignantClasseDAO;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import Model.Note;
import Model.Absence;
import java.util.ArrayList;
public class AdminController {
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField idUserField;
    @FXML
    private VBox contentBox;

    @FXML
    private Label titreLabel;

    private EtudiantDAO etudiantDAO = new EtudiantDAO();
    private NoteDAO noteDAO = new NoteDAO();
    private AbsenceDAO absenceDAO = new AbsenceDAO();
    private TableView<Etudiant> tableEtudiants;

    private TableView<Note> tableNotes;
    private TableView<Absence> tableAbsences;

    private EnseignantDAO enseignantDAO = new EnseignantDAO();
    private TableView<Enseignant> tableEnseignants;

    private ClasseDAO classeDAO = new ClasseDAO();
    private TableView<Classe> tableClasses;

    private MatiereDAO matiereDAO = new MatiereDAO();
    private TableView<Matiere> tableMatieres;

    // Après les autres DAO
    private EnseignantClasseDAO enseignantClasseDAO = new EnseignantClasseDAO();   // ← Ajoutez cette ligne


    private int genererIdUtilisateurLibre() {
        return (int) (Math.random() * 1000 + 10);
    }

    @FXML
    public void initialize() {
        afficherDashboard();
    }

    @FXML
    public void afficherEtudiants() {
        titreLabel.setText("Gestion des étudiants");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        tableEtudiants = new TableView<>();
        tableEtudiants.setPrefHeight(350);
        styliserTable(tableEtudiants);


        TableColumn<Etudiant, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idEtudiant"));

        TableColumn<Etudiant, String> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));

        TableColumn<Etudiant, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Etudiant, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Etudiant, String> colSexe = new TableColumn<>("Sexe");
        colSexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));

        TableColumn<Etudiant, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Etudiant, String> colTelephone = new TableColumn<>("Téléphone");
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));

        TableColumn<Etudiant, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Etudiant, String> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        tableEtudiants.getColumns().addAll(
                colId, colMatricule, colNom, colPrenom, colSexe,
                colEmail, colTelephone, colAdresse, colStatut
        );

        ObservableList<Etudiant> listeEtudiants =
                FXCollections.observableArrayList(etudiantDAO.listerEtudiants());

        tableEtudiants.setItems(listeEtudiants);

        TextField rechercheField = new TextField();
        rechercheField.setPromptText("Rechercher étudiant...");
        styliserChampRecherche(rechercheField);

        rechercheField.textProperty().addListener((observable, oldValue, newValue) -> {
            ObservableList<Etudiant> resultats = FXCollections.observableArrayList();

            String recherche = newValue.trim().toLowerCase();

            if (recherche.isEmpty()) {
                tableEtudiants.setItems(listeEtudiants);
                return;
            }

            boolean estNombre = recherche.matches("\\d+");

            for (Etudiant e : listeEtudiants) {

                if (estNombre) {
                    int idRecherche = Integer.parseInt(recherche);

                    if (e.getIdEtudiant() == idRecherche) {
                        resultats.add(e);
                    }

                } else {
                    if (safeLower(e.getMatricule()).contains(recherche)
                            || safeLower(e.getNom()).contains(recherche)
                            || safeLower(e.getPrenom()).contains(recherche)
                            || safeLower(e.getSexe()).contains(recherche)
                            || safeLower(e.getEmail()).contains(recherche)
                            || safeLower(e.getTelephone()).contains(recherche)
                            || safeLower(e.getAdresse()).contains(recherche)
                            || safeLower(e.getStatut()).contains(recherche)) {

                        resultats.add(e);
                    }
                }
            }

            tableEtudiants.setItems(resultats);
        });
        Button btnAjouter = new Button("Ajouter");
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");
        Button btnMoyenne = new Button("Voir moyenne");
        Button btnAbsences = new Button("Voir absences");
        btnAjouter.setOnAction(e -> ajouterEtudiant());
        btnModifier.setOnAction(e -> modifierEtudiant());
        btnSupprimer.setOnAction(e -> supprimerEtudiant());
        btnMoyenne.setOnAction(e -> afficherMoyenneEtudiant());
        btnMoyenne.setOnAction(e -> afficherMoyenneEtudiant());
        btnAbsences.setOnAction(e -> afficherAbsencesEtudiant());
        styliserBouton(btnAjouter, "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer, "#dc2626");
        styliserBouton(btnMoyenne, "#7c3aed");
        styliserBouton(btnAbsences, "#f97316");
        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer, btnMoyenne, btnAbsences);

        contentBox.getChildren().addAll(rechercheField, tableEtudiants, boutons);
        Label sousTitre = new Label("Ajoutez, modifiez, recherchez et gérez les étudiants inscrits.");
        sousTitre.setStyle("-fx-font-size: 15px; -fx-text-fill: #64748b;");
    }

    private void chargerEtudiants() {
        tableEtudiants.setItems(
                FXCollections.observableArrayList(etudiantDAO.listerEtudiants())
        );
    }

    private String safeLower(String value) {
        if (value == null) {
            return "";
        }
        return value.toLowerCase();
    }

    @FXML
    public void ajouterEtudiant() {

        Dialog<Etudiant> dialog = new Dialog<>();
        dialog.setTitle("Ajouter étudiant");
        dialog.setHeaderText("Remplir les informations de l'étudiant");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);


        TextField matriculeField = new TextField();
        TextField nomField = new TextField();
        TextField prenomField = new TextField();
        TextField sexeField = new TextField();
        TextField dateNaissanceField = new TextField();
        TextField emailField = new TextField();
        TextField telephoneField = new TextField();
        TextField adresseField = new TextField();
        TextField statutField = new TextField();


        matriculeField.setPromptText("Ex: ETU011");
        sexeField.setPromptText("HOMME/FEMME");
        dateNaissanceField.setPromptText("yyyy-mm-dd");
        statutField.setPromptText("ACTIF");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);


        grid.add(new Label("Matricule:"), 0, 1);
        grid.add(matriculeField, 1, 1);

        grid.add(new Label("Nom:"), 0, 2);
        grid.add(nomField, 1, 2);

        grid.add(new Label("Prénom:"), 0, 3);
        grid.add(prenomField, 1, 3);

        grid.add(new Label("Sexe:"), 0, 4);
        grid.add(sexeField, 1, 4);

        grid.add(new Label("Date naissance:"), 0, 5);
        grid.add(dateNaissanceField, 1, 5);

        grid.add(new Label("Email:"), 0, 6);
        grid.add(emailField, 1, 6);

        grid.add(new Label("Téléphone:"), 0, 7);
        grid.add(telephoneField, 1, 7);

        grid.add(new Label("Adresse:"), 0, 8);
        grid.add(adresseField, 1, 8);

        grid.add(new Label("Statut:"), 0, 9);
        grid.add(statutField, 1, 9);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                Etudiant e = new Etudiant();

                e.setIdUtilisateur(genererIdUtilisateurLibre());
                e.setMatricule(matriculeField.getText());
                e.setNom(nomField.getText());
                e.setPrenom(prenomField.getText());
                e.setSexe(sexeField.getText());
                e.setDateNaissance(Date.valueOf(dateNaissanceField.getText()));
                e.setEmail(emailField.getText());
                e.setTelephone(telephoneField.getText());
                e.setAdresse(adresseField.getText());
                e.setStatut(statutField.getText());

                return e;
            }
            return null;
        });

        Optional<Etudiant> result = dialog.showAndWait();

        if (result.isPresent()) {
            etudiantDAO.ajouterEtudiant(result.get());
            chargerEtudiants();
        }

    }

    @FXML
    public void modifierEtudiant() {
        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne un étudiant à modifier.");
            return;
        }

        Dialog<Etudiant> dialog = new Dialog<>();
        dialog.setTitle("Modifier étudiant");
        dialog.setHeaderText("Modifier les informations de l'étudiant");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        TextField nomField = new TextField(selected.getNom());
        TextField prenomField = new TextField(selected.getPrenom());
        TextField emailField = new TextField(selected.getEmail());
        TextField telephoneField = new TextField(selected.getTelephone());
        TextField adresseField = new TextField(selected.getAdresse());
        TextField statutField = new TextField(selected.getStatut());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(telephoneField, 1, 3);
        grid.add(new Label("Adresse:"), 0, 4);
        grid.add(adresseField, 1, 4);
        grid.add(new Label("Statut:"), 0, 5);
        grid.add(statutField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                selected.setNom(nomField.getText());
                selected.setPrenom(prenomField.getText());
                selected.setEmail(emailField.getText());
                selected.setTelephone(telephoneField.getText());
                selected.setAdresse(adresseField.getText());
                selected.setStatut(statutField.getText());
                return selected;
            }
            return null;
        });

        Optional<Etudiant> result = dialog.showAndWait();

        if (result.isPresent()) {
            etudiantDAO.modifierEtudiant(result.get());
            chargerEtudiants();
        }
    }

    @FXML
    public void supprimerEtudiant() {
        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne un étudiant à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Suppression étudiant");
        confirmation.setContentText("Voulez-vous vraiment supprimer : "
                + selected.getNom() + " " + selected.getPrenom() + " ?");

        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            etudiantDAO.supprimerEtudiant(selected.getIdEtudiant());
            chargerEtudiants();
            afficherMessage("Étudiant supprimé avec succès.");
        }
    }

    @FXML
    public void afficherMoyenneEtudiant() {
        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne un étudiant pour voir sa moyenne.");
            return;
        }

        double moyenne = noteDAO.calculerMoyenneEtudiant(selected.getIdEtudiant());
        String resultat = noteDAO.resultatEtudiant(selected.getIdEtudiant());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Moyenne générale");
        alert.setHeaderText("Résultat de l'étudiant");

        String message = "Étudiant : " + selected.getNom() + " " + selected.getPrenom()
                + "\n\nMoyenne générale : " + String.format("%.2f", moyenne) + " / 20"
                + "\nRésultat : " + resultat;

        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    public void afficherAbsencesEtudiant() {
        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne un étudiant pour voir ses absences.");
            return;
        }

        int totalAbsences = absenceDAO.calculerTotalAbsencesEtudiant(selected.getIdEtudiant());

        String niveauAlerte;

        if (totalAbsences >= 20) {
            niveauAlerte = "ALERTE CRITIQUE : absences très élevées";
        } else if (totalAbsences >= 10) {
            niveauAlerte = "ALERTE : absences élevées";
        } else {
            niveauAlerte = "Situation normale";
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Absences étudiant");
        alert.setHeaderText("Suivi des absences");

        String message = "Étudiant : " + selected.getNom() + " " + selected.getPrenom()
                + "\n\nNombre total d'heures d'absence : " + totalAbsences + " h"
                + "\nStatut absence : " + niveauAlerte;

        alert.setContentText(message);
        alert.showAndWait();
    }


    @FXML
    private void saveEtudiant() {

        Etudiant e = new Etudiant();

        e.setNom(nomField.getText());
        e.setPrenom(prenomField.getText());
        e.setEmail(emailField.getText());
        e.setIdUtilisateur(Integer.parseInt(idUserField.getText()));

        etudiantDAO.ajouterEtudiant(e);

        chargerEtudiants(); // refresh table
    }

    private void afficherMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void styliserBouton(Button bouton, String couleur) {
        bouton.setStyle(
                "-fx-background-color: " + couleur + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 11 20;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.18), 10, 0, 0, 3);"
        );
    }

    private void styliserChampRecherche(TextField field) {
        field.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 16;" +
                        "-fx-border-radius: 16;" +
                        "-fx-border-color: #cbd5e1;" +
                        "-fx-padding: 12 16;" +
                        "-fx-font-size: 14px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.08), 10, 0, 0, 2);"
        );
    }

    private void styliserTable(TableView<?> table) {
        table.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 18;" +
                        "-fx-border-radius: 18;" +
                        "-fx-border-color: #e2e8f0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.12), 18, 0, 0, 5);"
        );
    }

    @FXML
    public void afficherEnseignants() {
        titreLabel.setText("Gestion des enseignants");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        tableEnseignants = new TableView<>();
        tableEnseignants.setPrefHeight(430);
        styliserTable(tableEnseignants);
        TableColumn<Enseignant, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idEnseignant"));

        TableColumn<Enseignant, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Enseignant, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Enseignant, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Enseignant, String> colSpecialite = new TableColumn<>("Spécialité");
        colSpecialite.setCellValueFactory(new PropertyValueFactory<>("specialite"));

        TableColumn<Enseignant, String> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        tableEnseignants.getColumns().addAll(
                colId, colNom, colPrenom, colEmail, colSpecialite, colStatut
        );

        ObservableList<Enseignant> liste =
                FXCollections.observableArrayList(enseignantDAO.listerEnseignants());

        tableEnseignants.setItems(liste);

        // 🔍 Champ recherche
        TextField rechercheField = new TextField();
        rechercheField.setPromptText("Rechercher enseignant...");

        styliserChampRecherche(rechercheField);
        rechercheField.textProperty().addListener((obs, oldVal, newVal) -> {
            ObservableList<Enseignant> resultats = FXCollections.observableArrayList();

            for (Enseignant e : liste) {
                if (e.getNom().toLowerCase().contains(newVal.toLowerCase())
                        || e.getPrenom().toLowerCase().contains(newVal.toLowerCase())
                        || e.getEmail().toLowerCase().contains(newVal.toLowerCase())
                        || e.getSpecialite().toLowerCase().contains(newVal.toLowerCase())
                        || e.getStatut().toLowerCase().contains(newVal.toLowerCase())
                        || String.valueOf(e.getIdEnseignant()).contains(newVal)) {

                    resultats.add(e);
                }
            }

            tableEnseignants.setItems(resultats);
        });
        Button btnAjouter = new Button("Ajouter");
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");
        Button btnEtudiantsLies = new Button("Voir étudiants liés");
        btnAjouter.setOnAction(e -> ajouterEnseignant());
        btnModifier.setOnAction(e -> modifierEnseignant());
        btnSupprimer.setOnAction(e -> supprimerEnseignant());
        btnEtudiantsLies.setOnAction(e -> afficherEtudiantsLiesEnseignant());
        styliserBouton(btnAjouter, "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer, "#dc2626");
        styliserBouton(btnEtudiantsLies, "#7c3aed");

        Button btnAffecterClasse = new Button("Affecter à une classe");
        styliserBouton(btnAffecterClasse, "#0891b2");
        btnAffecterClasse.setOnAction(e -> affecterEnseignantClasse());
        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer, btnEtudiantsLies, btnAffecterClasse);
        contentBox.getChildren().addAll(rechercheField, tableEnseignants, boutons);
    }

    @FXML
    public void ajouterEnseignant() {
        Dialog<Enseignant> dialog = new Dialog<>();
        dialog.setTitle("Ajouter enseignant");
        dialog.setHeaderText("Remplir les informations de l'enseignant");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        TextField idUtilisateurField = new TextField();
        TextField matriculeField = new TextField();
        TextField nomField = new TextField();
        TextField prenomField = new TextField();
        TextField emailField = new TextField();
        TextField telephoneField = new TextField();
        TextField specialiteField = new TextField();
        TextField statutField = new TextField();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("ID utilisateur:"), 0, 0);
        grid.add(idUtilisateurField, 1, 0);
        grid.add(new Label("Matricule:"), 0, 1);
        grid.add(matriculeField, 1, 1);
        grid.add(new Label("Nom:"), 0, 2);
        grid.add(nomField, 1, 2);
        grid.add(new Label("Prénom:"), 0, 3);
        grid.add(prenomField, 1, 3);
        grid.add(new Label("Email:"), 0, 4);
        grid.add(emailField, 1, 4);
        grid.add(new Label("Téléphone:"), 0, 5);
        grid.add(telephoneField, 1, 5);
        grid.add(new Label("Spécialité:"), 0, 6);
        grid.add(specialiteField, 1, 6);
        grid.add(new Label("Statut:"), 0, 7);
        grid.add(statutField, 1, 7);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                Enseignant ens = new Enseignant();

                ens.setIdUtilisateur(Integer.parseInt(idUtilisateurField.getText()));
                ens.setMatriculeEnseignant(matriculeField.getText());
                ens.setNom(nomField.getText());
                ens.setPrenom(prenomField.getText());
                ens.setEmail(emailField.getText());
                ens.setTelephone(telephoneField.getText());
                ens.setSpecialite(specialiteField.getText());
                ens.setStatut(statutField.getText());

                return ens;
            }
            return null;
        });

        Optional<Enseignant> result = dialog.showAndWait();

        if (result.isPresent()) {
            enseignantDAO.ajouterEnseignant(result.get());
            afficherEnseignants();
        }
    }

    @FXML
    private void modifierEnseignant() {

        Enseignant selected = tableEnseignants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionnez un enseignant à modifier !");
            return;
        }

        Dialog<Enseignant> dialog = new Dialog<>();
        dialog.setTitle("Modifier enseignant");

        ButtonType btnModifier = new ButtonType("Modifier", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnModifier, ButtonType.CANCEL);

        TextField nomField = new TextField(selected.getNom());
        TextField prenomField = new TextField(selected.getPrenom());
        TextField emailField = new TextField(selected.getEmail());
        TextField telephoneField = new TextField(selected.getTelephone());
        TextField specialiteField = new TextField(selected.getSpecialite());
        TextField statutField = new TextField(selected.getStatut());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);

        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);

        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);

        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(telephoneField, 1, 3);

        grid.add(new Label("Spécialité:"), 0, 4);
        grid.add(specialiteField, 1, 4);

        grid.add(new Label("Statut:"), 0, 5);
        grid.add(statutField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnModifier) {
                selected.setNom(nomField.getText());
                selected.setPrenom(prenomField.getText());
                selected.setEmail(emailField.getText());
                selected.setTelephone(telephoneField.getText());
                selected.setSpecialite(specialiteField.getText());
                selected.setStatut(statutField.getText());
                return selected;
            }
            return null;
        });

        Optional<Enseignant> result = dialog.showAndWait();

        if (result.isPresent()) {
            enseignantDAO.modifierEnseignant(result.get());
            afficherEnseignants();
        }
    }

    @FXML
    private void supprimerEnseignant() {

        Enseignant selected = tableEnseignants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionnez un enseignant à supprimer !");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Suppression enseignant");
        confirmation.setContentText("Voulez-vous supprimer : "
                + selected.getNom() + " " + selected.getPrenom() + " ?");

        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            enseignantDAO.supprimerEnseignant(selected.getIdEnseignant());
            afficherEnseignants();
            afficherMessage("Enseignant supprimé avec succès !");
        }
    }
    public void gererEtudiantsClasse() {
        Classe selected = tableClasses.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherMessage("Sélectionnez une classe d'abord !");
            return;
        }

        // Récupérer tous les étudiants et ceux déjà inscrits
        List<Etudiant> tousLesEtudiants = etudiantDAO.listerEtudiants();
        List<Etudiant> dejaDansClasse = etudiantDAO.listerEtudiantsParClasse(selected.getIdClasse());
        List<Integer> idsDejaInscrits = new ArrayList<>();
        for (Etudiant e : dejaDansClasse) idsDejaInscrits.add(e.getIdEtudiant());

        // Créer la fenêtre
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Gérer étudiants — " + selected.getNomClasse());
        dialog.setHeaderText("Cochez les étudiants à inscrire dans cette classe");
        dialog.getDialogPane().getButtonTypes().addAll(
                new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE),
                ButtonType.CANCEL
        );

        // Liste avec cases à cocher
        VBox listeBox = new VBox(8);
        listeBox.setStyle("-fx-padding: 10;");
        List<CheckBox> checkBoxes = new ArrayList<>();

        for (Etudiant e : tousLesEtudiants) {
            CheckBox cb = new CheckBox(e.getMatricule() + " — " + e.getNom() + " " + e.getPrenom());
            cb.setUserData(e);
            cb.setSelected(idsDejaInscrits.contains(e.getIdEtudiant()));
            checkBoxes.add(cb);
            listeBox.getChildren().add(cb);
        }

        ScrollPane scroll = new ScrollPane(listeBox);
        scroll.setPrefHeight(350);
        scroll.setPrefWidth(450);
        dialog.getDialogPane().setContent(scroll);

        dialog.setResultConverter(button -> {
            if (button.getButtonData() == ButtonBar.ButtonData.OK_DONE) {
                InscriptionDAO inscriptionDAO = new InscriptionDAO();

                for (CheckBox cb : checkBoxes) {
                    Etudiant e = (Etudiant) cb.getUserData();
                    boolean estCoche = cb.isSelected();
                    boolean estDejaInscrit = idsDejaInscrits.contains(e.getIdEtudiant());

                    if (estCoche && !estDejaInscrit) {
                        // Ajouter l'inscription
                        Inscription insc = new Inscription();
                        insc.setIdEtudiant(e.getIdEtudiant());
                        insc.setIdClasse(selected.getIdClasse());
                        insc.setAnneeUniversitaire("2024-2025");
                        insc.setDateInscription(Date.valueOf(java.time.LocalDate.now()));
                        insc.setStatut("actif");
                        inscriptionDAO.ajouterInscription(insc);
                    } else if (!estCoche && estDejaInscrit) {
                        // Supprimer l'inscription — ajouter cette méthode dans InscriptionDAO
                        inscriptionDAO.supprimerInscriptionParEtudiantEtClasse(
                                e.getIdEtudiant(), selected.getIdClasse()
                        );
                    }
                }
                afficherMessage("Inscriptions mises à jour avec succès !");
            }
            return null;
        });

        dialog.showAndWait();
    }
    @FXML
    public void afficherClasses() {
        titreLabel.setText("Gestion des classes");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        tableClasses = new TableView<>();
        tableClasses.setPrefHeight(430);
        styliserTable(tableClasses);
        TableColumn<Classe, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idClasse"));

        TableColumn<Classe, String> colCode = new TableColumn<>("Code");
        colCode.setCellValueFactory(new PropertyValueFactory<>("codeClasse"));

        TableColumn<Classe, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomClasse"));

        TableColumn<Classe, String> colNiveau = new TableColumn<>("Niveau");
        colNiveau.setCellValueFactory(new PropertyValueFactory<>("niveau"));

        TableColumn<Classe, Integer> colCapacite = new TableColumn<>("Capacité");
        colCapacite.setCellValueFactory(new PropertyValueFactory<>("capacite"));

        tableClasses.getColumns().addAll(colId, colCode, colNom, colNiveau, colCapacite);

        tableClasses.setItems(
                FXCollections.observableArrayList(classeDAO.listerClasses())
        );

        Button btnAjouter = new Button("Ajouter");
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");

        btnAjouter.setOnAction(e -> ajouterClasse());
        btnModifier.setOnAction(e -> modifierClasse());
        btnSupprimer.setOnAction(e -> supprimerClasse());
        styliserBouton(btnAjouter, "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer, "#dc2626");
        Button btnGererEtudiants = new Button("👥 Gérer étudiants");
        styliserBouton(btnGererEtudiants, "#7c3aed");
        btnGererEtudiants.setOnAction(e -> gererEtudiantsClasse());
        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer, btnGererEtudiants);
        contentBox.getChildren().addAll(tableClasses, boutons);
    }

    @FXML
    public void ajouterClasse() {
        Dialog<Classe> dialog = new Dialog<>();
        dialog.setTitle("Ajouter classe");
        dialog.setHeaderText("Remplir les informations de la classe");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        TextField codeField = new TextField();
        TextField nomField = new TextField();
        TextField niveauField = new TextField();
        TextField capaciteField = new TextField();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Code classe:"), 0, 0);
        grid.add(codeField, 1, 0);

        grid.add(new Label("Nom classe:"), 0, 1);
        grid.add(nomField, 1, 1);

        grid.add(new Label("Niveau:"), 0, 2);
        grid.add(niveauField, 1, 2);

        grid.add(new Label("Capacité:"), 0, 3);
        grid.add(capaciteField, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                Classe c = new Classe();

                c.setCodeClasse(codeField.getText());
                c.setNomClasse(nomField.getText());
                c.setNiveau(niveauField.getText());
                c.setCapacite(Integer.parseInt(capaciteField.getText()));

                return c;
            }
            return null;
        });

        Optional<Classe> result = dialog.showAndWait();

        if (result.isPresent()) {
            classeDAO.ajouterClasse(result.get());
            afficherClasses();
        }
    }

    @FXML
    public void modifierClasse() {
        Classe selected = tableClasses.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne une classe à modifier.");
            return;
        }

        Dialog<Classe> dialog = new Dialog<>();
        dialog.setTitle("Modifier classe");
        dialog.setHeaderText("Modifier les informations de la classe");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        TextField codeField = new TextField(selected.getCodeClasse());
        TextField nomField = new TextField(selected.getNomClasse());
        TextField niveauField = new TextField(selected.getNiveau());
        TextField capaciteField = new TextField(String.valueOf(selected.getCapacite()));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Code classe:"), 0, 0);
        grid.add(codeField, 1, 0);

        grid.add(new Label("Nom classe:"), 0, 1);
        grid.add(nomField, 1, 1);

        grid.add(new Label("Niveau:"), 0, 2);
        grid.add(niveauField, 1, 2);

        grid.add(new Label("Capacité:"), 0, 3);
        grid.add(capaciteField, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                selected.setCodeClasse(codeField.getText());
                selected.setNomClasse(nomField.getText());
                selected.setNiveau(niveauField.getText());
                selected.setCapacite(Integer.parseInt(capaciteField.getText()));

                return selected;
            }
            return null;
        });

        Optional<Classe> result = dialog.showAndWait();

        if (result.isPresent()) {
            classeDAO.modifierClasse(result.get());
            afficherClasses();
        }
    }

    @FXML
    public void supprimerClasse() {
        Classe selected = tableClasses.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne une classe à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Suppression classe");
        confirmation.setContentText("Voulez-vous vraiment supprimer : "
                + selected.getNomClasse() + " ?");

        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            classeDAO.supprimerClasse(selected.getIdClasse());
            afficherClasses();
            afficherMessage("Classe supprimée avec succès.");
        }
    }

    @FXML
    public void afficherMatieres() {
        contentBox.getChildren().clear();

        tableMatieres = new TableView<>();
        styliserTable(tableMatieres);
        tableMatieres.setPrefHeight(430);
        TableColumn<Matiere, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Matiere, String> colCode = new TableColumn<>("Code");
        colCode.setCellValueFactory(new PropertyValueFactory<>("codeMatiere"));

        TableColumn<Matiere, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomMatiere"));

        TableColumn<Matiere, Double> colCoef = new TableColumn<>("Coef");
        colCoef.setCellValueFactory(new PropertyValueFactory<>("coefficient"));

        TableColumn<Matiere, Integer> colSemestre = new TableColumn<>("Semestre");
        colSemestre.setCellValueFactory(new PropertyValueFactory<>("semestre"));

        TableColumn<Matiere, Integer> colVolume = new TableColumn<>("Volume");
        colVolume.setCellValueFactory(new PropertyValueFactory<>("volumeHoraire"));

        TableColumn<Matiere, Integer> colEnseignant = new TableColumn<>("ID Enseignant");
        colEnseignant.setCellValueFactory(new PropertyValueFactory<>("idEnseignant"));
        tableMatieres.getColumns().addAll(
                colId, colCode, colNom, colCoef, colSemestre, colVolume, colEnseignant
        );
        List<Matiere> liste = matiereDAO.listerMatieres();
        ObservableList<Matiere> listeMatieres = FXCollections.observableArrayList(liste);
        tableMatieres.setItems(listeMatieres);

        TextField rechercheField = new TextField();
        rechercheField.setPromptText("Rechercher matière...");
        rechercheField.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-radius: 14;" +
                        "-fx-border-color: #cbd5e1;" +
                        "-fx-padding: 12;" +
                        "-fx-font-size: 14px;"
        );

        rechercheField.textProperty().addListener((observable, oldValue, newValue) -> {
            ObservableList<Matiere> resultats = FXCollections.observableArrayList();

            String recherche = newValue.trim().toLowerCase();

            if (recherche.isEmpty()) {
                tableMatieres.setItems(listeMatieres);
                return;
            }

            for (Matiere m : listeMatieres) {
                if (String.valueOf(m.getIdMatiere()).contains(recherche)
                        || safeLower(m.getCodeMatiere()).contains(recherche)
                        || safeLower(m.getNomMatiere()).contains(recherche)
                        || String.valueOf(m.getCoefficient()).contains(recherche)
                        || String.valueOf(m.getSemestre()).contains(recherche)
                        || String.valueOf(m.getVolumeHoraire()).contains(recherche)
                        || String.valueOf(m.getIdEnseignant()).contains(recherche)) {

                    resultats.add(m);
                }
            }

            tableMatieres.setItems(resultats);
        });

        Button btnAjouter = new Button("Ajouter");
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");

        btnAjouter.setOnAction(e -> ajouterMatiere());
        btnModifier.setOnAction(e -> modifierMatiere());
        btnSupprimer.setOnAction(e -> supprimerMatiere());
        styliserBouton(btnAjouter, "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer, "#dc2626");
        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer);

        contentBox.getChildren().addAll(rechercheField, tableMatieres, boutons);
    }

    @FXML
    public void ajouterMatiere() {
        Dialog<Matiere> dialog = new Dialog<>();
        dialog.setTitle("Ajouter matière");
        dialog.setHeaderText("Créer une nouvelle matière et lier un enseignant");

        ButtonType btnOk = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnOk, ButtonType.CANCEL);

        TextField code = new TextField();
        TextField nom = new TextField();
        TextField coef = new TextField();
        TextField semestre = new TextField();
        TextField volume = new TextField();

        ComboBox<Enseignant> comboEnseignant = new ComboBox<>();
        comboEnseignant.setItems(FXCollections.observableArrayList(enseignantDAO.listerEnseignants()));
        comboEnseignant.setPromptText("Choisir un enseignant");

        code.setPromptText("Ex: JAVA101");
        nom.setPromptText("Ex: Programmation Java");
        coef.setPromptText("Ex: 2.5");
        semestre.setPromptText("Ex: 1");
        volume.setPromptText("Ex: 40");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setStyle("-fx-padding: 20;");

        grid.add(new Label("Code:"), 0, 0);
        grid.add(code, 1, 0);

        grid.add(new Label("Nom:"), 0, 1);
        grid.add(nom, 1, 1);

        grid.add(new Label("Coefficient:"), 0, 2);
        grid.add(coef, 1, 2);

        grid.add(new Label("Semestre:"), 0, 3);
        grid.add(semestre, 1, 3);

        grid.add(new Label("Volume horaire:"), 0, 4);
        grid.add(volume, 1, 4);

        grid.add(new Label("Enseignant:"), 0, 5);
        grid.add(comboEnseignant, 1, 5);

        dialog.getDialogPane().setContent(grid);

        Button enregistrerButton = (Button) dialog.getDialogPane().lookupButton(btnOk);
        enregistrerButton.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
            if (code.getText().trim().isEmpty()
                    || nom.getText().trim().isEmpty()
                    || coef.getText().trim().isEmpty()
                    || semestre.getText().trim().isEmpty()
                    || volume.getText().trim().isEmpty()
                    || comboEnseignant.getValue() == null) {

                afficherMessage("Veuillez remplir tous les champs et choisir un enseignant.");
                event.consume();
                return;
            }

            try {
                Double.parseDouble(coef.getText().trim());
                Integer.parseInt(semestre.getText().trim());
                Integer.parseInt(volume.getText().trim());
            } catch (NumberFormatException ex) {
                afficherMessage("Coefficient, semestre et volume doivent être des nombres valides.");
                event.consume();
            }
        });

        dialog.setResultConverter(button -> {
            if (button == btnOk) {
                Enseignant enseignantSelectionne = comboEnseignant.getValue();

                Matiere m = new Matiere();
                m.setCodeMatiere(code.getText().trim());
                m.setNomMatiere(nom.getText().trim());
                m.setCoefficient(Double.parseDouble(coef.getText().trim()));
                m.setSemestre(Integer.parseInt(semestre.getText().trim()));
                m.setVolumeHoraire(Integer.parseInt(volume.getText().trim()));
                m.setIdEnseignant(enseignantSelectionne.getIdEnseignant());

                return m;
            }
            return null;
        });

        Optional<Matiere> result = dialog.showAndWait();

        if (result.isPresent()) {
            matiereDAO.ajouterMatiere(result.get());
            afficherMatieres();
            afficherMessage("Matière ajoutée avec succès.");
        }
    }

    @FXML
    public void modifierMatiere() {

        Matiere selected = tableMatieres.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne une matière à modifier.");
            return;
        }

        Dialog<Matiere> dialog = new Dialog<>();
        dialog.setTitle("Modifier matière");
        dialog.setHeaderText("Modifier la matière et son enseignant");

        ButtonType btnOk = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnOk, ButtonType.CANCEL);

        TextField code = new TextField(selected.getCodeMatiere());
        TextField nom = new TextField(selected.getNomMatiere());
        TextField coef = new TextField(String.valueOf(selected.getCoefficient()));
        TextField semestre = new TextField(String.valueOf(selected.getSemestre()));
        TextField volume = new TextField(String.valueOf(selected.getVolumeHoraire()));

        ComboBox<Enseignant> comboEnseignant = new ComboBox<>();
        ObservableList<Enseignant> enseignants =
                FXCollections.observableArrayList(enseignantDAO.listerEnseignants());
        comboEnseignant.setItems(enseignants);

        for (Enseignant ens : enseignants) {
            if (ens.getIdEnseignant() == selected.getIdEnseignant()) {
                comboEnseignant.setValue(ens);
                break;
            }
        }

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setStyle("-fx-padding: 20;");

        grid.add(new Label("Code:"), 0, 0);
        grid.add(code, 1, 0);

        grid.add(new Label("Nom:"), 0, 1);
        grid.add(nom, 1, 1);

        grid.add(new Label("Coefficient:"), 0, 2);
        grid.add(coef, 1, 2);

        grid.add(new Label("Semestre:"), 0, 3);
        grid.add(semestre, 1, 3);

        grid.add(new Label("Volume horaire:"), 0, 4);
        grid.add(volume, 1, 4);

        grid.add(new Label("Enseignant:"), 0, 5);
        grid.add(comboEnseignant, 1, 5);

        dialog.getDialogPane().setContent(grid);

        Button enregistrerButton = (Button) dialog.getDialogPane().lookupButton(btnOk);
        enregistrerButton.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
            if (code.getText().trim().isEmpty()
                    || nom.getText().trim().isEmpty()
                    || coef.getText().trim().isEmpty()
                    || semestre.getText().trim().isEmpty()
                    || volume.getText().trim().isEmpty()
                    || comboEnseignant.getValue() == null) {

                afficherMessage("Veuillez remplir tous les champs et choisir un enseignant.");
                event.consume();
                return;
            }

            try {
                Double.parseDouble(coef.getText().trim());
                Integer.parseInt(semestre.getText().trim());
                Integer.parseInt(volume.getText().trim());
            } catch (NumberFormatException ex) {
                afficherMessage("Coefficient, semestre et volume doivent être des nombres valides.");
                event.consume();
            }
        });

        dialog.setResultConverter(button -> {
            if (button == btnOk) {
                Enseignant enseignantSelectionne = comboEnseignant.getValue();

                selected.setCodeMatiere(code.getText().trim());
                selected.setNomMatiere(nom.getText().trim());
                selected.setCoefficient(Double.parseDouble(coef.getText().trim()));
                selected.setSemestre(Integer.parseInt(semestre.getText().trim()));
                selected.setVolumeHoraire(Integer.parseInt(volume.getText().trim()));
                selected.setIdEnseignant(enseignantSelectionne.getIdEnseignant());

                return selected;
            }
            return null;
        });

        Optional<Matiere> result = dialog.showAndWait();

        if (result.isPresent()) {
            matiereDAO.modifierMatiere(result.get());
            afficherMatieres();
            afficherMessage("Matière modifiée avec succès.");
        }
    }

    @FXML
    public void supprimerMatiere() {

        Matiere selected = tableMatieres.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne une matière à supprimer.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation");
        confirm.setHeaderText("Suppression matière");
        confirm.setContentText("Supprimer : " + selected.getNomMatiere() + " ?");

        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            matiereDAO.supprimerMatiere(selected.getIdMatiere());
            afficherMatieres();
            afficherMessage("Matière supprimée avec succès.");
        }
    }

    @FXML
    public void afficherEtudiantsLiesEnseignant() {
        Enseignant selected = tableEnseignants.getSelectionModel().getSelectedItem();

        if (selected == null) {
            afficherMessage("Sélectionne un enseignant pour voir ses étudiants liés.");
            return;
        }

        List<Etudiant> etudiantsLies =
                etudiantDAO.listerEtudiantsParEnseignant(selected.getIdEnseignant());

        if (etudiantsLies.isEmpty()) {
            afficherMessage("Aucun étudiant lié à cet enseignant pour le moment.");
            return;
        }

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Étudiants liés");
        dialog.setHeaderText("Étudiants liés à : " + selected.getNom() + " " + selected.getPrenom());

        ButtonType fermer = new ButtonType("Fermer", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().add(fermer);

        TableView<Etudiant> table = new TableView<>();
        table.setPrefWidth(800);
        table.setPrefHeight(400);

        TableColumn<Etudiant, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idEtudiant"));

        TableColumn<Etudiant, String> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));

        TableColumn<Etudiant, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Etudiant, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Etudiant, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Etudiant, String> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        table.getColumns().addAll(colId, colMatricule, colNom, colPrenom, colEmail, colStatut);
        table.setItems(FXCollections.observableArrayList(etudiantsLies));

        VBox box = new VBox(12);
        box.setStyle("-fx-padding: 18;");
        box.getChildren().add(table);

        dialog.getDialogPane().setContent(box);
        dialog.showAndWait();
    }

    @FXML
    public void afficherDashboard() {
        titreLabel.setText("Dashboard intelligent");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        int totalEtudiants = etudiantDAO.listerEtudiants().size();
        int totalEnseignants = enseignantDAO.listerEnseignants().size();
        int totalClasses = classeDAO.listerClasses().size();
        int totalMatieres = matiereDAO.listerMatieres().size();

        int totalEtudiantsActifs = 0;

        for (Etudiant e : etudiantDAO.listerEtudiants()) {
            if (e.getStatut() != null && e.getStatut().equalsIgnoreCase("ACTIF")) {
                totalEtudiantsActifs++;
            }
        }

        Label welcome = new Label("Bienvenue dans votre centre de contrôle scolaire");
        welcome.setStyle("-fx-font-size: 16px; -fx-text-fill: #64748b;");

        Label badge = new Label("Système connecté à MySQL • JavaFX Admin Panel");
        badge.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 18;" +
                        "-fx-padding: 10 18;" +
                        "-fx-text-fill: #475569;" +
                        "-fx-font-size: 13px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.10), 12, 0, 0, 3);"
        );

        HBox headerInfo = new HBox(15, welcome, badge);
        headerInfo.setStyle("-fx-alignment: center-left;");

        HBox ligne1 = new HBox(22);
        HBox ligne2 = new HBox(22);

        VBox card1 = creerCarteStat("Étudiants", totalEtudiants, "Total inscrits", "#6366f1", "#8b5cf6");
        VBox card2 = creerCarteStat("Enseignants", totalEnseignants, "Équipe pédagogique", "#0ea5e9", "#2563eb");
        VBox card3 = creerCarteStat("Classes", totalClasses, "Groupes disponibles", "#22c55e", "#16a34a");
        VBox card4 = creerCarteStat("Matières", totalMatieres, "Modules enseignés", "#f97316", "#ea580c");
        VBox card5 = creerCarteStat("Actifs", totalEtudiantsActifs, "Étudiants actifs", "#14b8a6", "#0f766e");

        ligne1.getChildren().addAll(card1, card2, card3);
        ligne2.getChildren().addAll(card4, card5);

        VBox infoBox = new VBox(8);
        infoBox.setStyle(
                "-fx-background-color: rgba(255,255,255,0.95);" +
                        "-fx-background-radius: 26;" +
                        "-fx-padding: 24;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.13), 22, 0, 0, 6);"
        );

        Label infoTitle = new Label("Résumé rapide");
        infoTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

        Label infoText = new Label(
                "Votre espace admin permet de gérer les étudiants, enseignants, classes, matières, notes et absences depuis une interface centralisée."
        );
        infoText.setWrapText(true);
        infoText.setStyle("-fx-font-size: 14px; -fx-text-fill: #475569;");

        infoBox.getChildren().addAll(infoTitle, infoText);

        contentBox.getChildren().addAll(headerInfo, ligne1, ligne2, infoBox);
    }

    private VBox creerCarteStat(String titre, int nombre, String sousTitre, String couleur1, String couleur2) {
        Label titreCarte = new Label(titre);
        titreCarte.setStyle(
                "-fx-font-size: 17px;" +
                        "-fx-text-fill: rgba(255,255,255,0.95);" +
                        "-fx-font-weight: bold;"
        );

        Label nombreCarte = new Label(String.valueOf(nombre));
        nombreCarte.setStyle(
                "-fx-font-size: 48px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label sousTitreCarte = new Label(sousTitre);
        sousTitreCarte.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: rgba(255,255,255,0.86);"
        );

        Label miniBadge = new Label("Live");
        miniBadge.setStyle(
                "-fx-background-color: rgba(255,255,255,0.22);" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 5 12;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;"
        );

        HBox topLine = new HBox();
        topLine.setSpacing(10);
        topLine.getChildren().addAll(titreCarte, miniBadge);

        VBox carte = new VBox(10);
        carte.setPrefWidth(245);
        carte.setPrefHeight(170);
        carte.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, " + couleur1 + ", " + couleur2 + ");" +
                        "-fx-padding: 24;" +
                        "-fx-background-radius: 30;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.32), 28, 0, 0, 9);"
        );

        carte.setOnMouseEntered(e -> carte.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, " + couleur1 + ", " + couleur2 + ");" +
                        "-fx-padding: 24;" +
                        "-fx-background-radius: 30;" +
                        "-fx-scale-x: 1.03;" +
                        "-fx-scale-y: 1.03;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.42), 34, 0, 0, 12);"
        ));

        carte.setOnMouseExited(e -> carte.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, " + couleur1 + ", " + couleur2 + ");" +
                        "-fx-padding: 24;" +
                        "-fx-background-radius: 30;" +
                        "-fx-scale-x: 1;" +
                        "-fx-scale-y: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.32), 28, 0, 0, 9);"
        ));

        carte.getChildren().addAll(topLine, nombreCarte, sousTitreCarte);

        return carte;
    }
    @FXML
    public void seDeconnecter(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/View/Login/Login.fxml"));

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void affecterEnseignantClasse() {
        Enseignant selected = tableEnseignants.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherMessage("Sélectionnez un enseignant d'abord !");
            return;
        }

        // Récupérer toutes les classes et celles déjà affectées
        List<Classe> toutesLesClasses = classeDAO.listerClasses();
        List<Integer> idsDejaAffectes = enseignantClasseDAO.listerIdClassesParEnseignant(selected.getIdEnseignant());

        // Créer la fenêtre
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Affecter à une classe");
        dialog.setHeaderText("Enseignant : " + selected.getNom() + " " + selected.getPrenom()
                + "\nCochez les classes à affecter");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        // Liste avec cases à cocher
        VBox listeBox = new VBox(10);
        listeBox.setStyle("-fx-padding: 15;");
        List<CheckBox> checkBoxes = new ArrayList<>();

        for (Classe c : toutesLesClasses) {
            CheckBox cb = new CheckBox(c.getCodeClasse() + "  —  " + c.getNomClasse() + "  (" + c.getNiveau() + ")");
            cb.setUserData(c);
            cb.setSelected(idsDejaAffectes.contains(c.getIdClasse()));
            cb.setStyle("-fx-font-size: 13px;");
            checkBoxes.add(cb);
            listeBox.getChildren().add(cb);
        }

        ScrollPane scroll = new ScrollPane(listeBox);
        scroll.setPrefHeight(300);
        scroll.setPrefWidth(480);
        scroll.setFitToWidth(true);
        dialog.getDialogPane().setContent(scroll);

        dialog.setResultConverter(button -> {
            if (button.getButtonData() == ButtonBar.ButtonData.OK_DONE) {

                for (CheckBox cb : checkBoxes) {
                    Classe c = (Classe) cb.getUserData();
                    boolean estCoche = cb.isSelected();
                    boolean estDejaAffecte = idsDejaAffectes.contains(c.getIdClasse());

                    if (estCoche && !estDejaAffecte) {
                        // Ajouter l'affectation
                        enseignantClasseDAO.ajouterAffectation(
                                selected.getIdEnseignant(), c.getIdClasse()
                        );
                    } else if (!estCoche && estDejaAffecte) {
                        // Supprimer l'affectation
                        enseignantClasseDAO.supprimerAffectation(
                                selected.getIdEnseignant(), c.getIdClasse()
                        );
                    }
                }
                afficherMessage("Classes affectées avec succès à "
                        + selected.getNom() + " " + selected.getPrenom() + " !");
            }
            return null;
        });

        dialog.showAndWait();
    }

    @FXML
    public void afficherNotes() {
        titreLabel.setText("Gestion des Notes");
        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        tableNotes = new TableView<>();
        tableNotes.setPrefHeight(350);
        styliserTable(tableNotes);

        TableColumn<Note, Integer> colId        = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idNote"));

        TableColumn<Note, Integer> colEtudiant  = new TableColumn<>("ID Étudiant");
        colEtudiant.setCellValueFactory(new PropertyValueFactory<>("idEtudiant"));

        TableColumn<Note, Integer> colMatiere   = new TableColumn<>("ID Matière");
        colMatiere.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Note, String> colType       = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("typeNote"));

        TableColumn<Note, Double> colValeur     = new TableColumn<>("Note /20");
        colValeur.setCellValueFactory(new PropertyValueFactory<>("valeur"));

        TableColumn<Note, Integer> colSemestre  = new TableColumn<>("Semestre");
        colSemestre.setCellValueFactory(new PropertyValueFactory<>("semestre"));

        TableColumn<Note, String> colCommentaire= new TableColumn<>("Commentaire");
        colCommentaire.setCellValueFactory(new PropertyValueFactory<>("commentaire"));

        tableNotes.getColumns().addAll(colId, colEtudiant, colMatiere, colType, colValeur, colSemestre, colCommentaire);

        ObservableList<Note> listeNotes = FXCollections.observableArrayList(noteDAO.listerNotes());
        tableNotes.setItems(listeNotes);

        // Recherche
        TextField rechercheField = new TextField();
        rechercheField.setPromptText("Rechercher par ID étudiant ou type de note...");
        styliserChampRecherche(rechercheField);
        rechercheField.textProperty().addListener((obs, oldVal, newVal) -> {
            ObservableList<Note> resultats = FXCollections.observableArrayList();
            for (Note n : listeNotes) {
                if (String.valueOf(n.getIdEtudiant()).contains(newVal)
                        || String.valueOf(n.getIdMatiere()).contains(newVal)
                        || (n.getTypeNote() != null && n.getTypeNote().toLowerCase().contains(newVal.toLowerCase()))
                        || String.valueOf(n.getValeur()).contains(newVal)) {
                    resultats.add(n);
                }
            }
            tableNotes.setItems(resultats);
        });

        Button btnAjouter  = new Button("Ajouter note");
        Button btnModifier = new Button("Modifier note");
        Button btnSupprimer= new Button("Supprimer note");
        Button btnBulletin = new Button("Voir bulletin étudiant");

        btnAjouter.setOnAction(e -> ajouterNote());
        btnModifier.setOnAction(e -> modifierNote());
        btnSupprimer.setOnAction(e -> supprimerNote());
        btnBulletin.setOnAction(e -> afficherBulletinEtudiant());

        styliserBouton(btnAjouter,  "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer,"#dc2626");
        styliserBouton(btnBulletin, "#7c3aed");

        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer, btnBulletin);
        contentBox.getChildren().addAll(rechercheField, tableNotes, boutons);
    }

    private void chargerNotes() {
        tableNotes.setItems(FXCollections.observableArrayList(noteDAO.listerNotes()));
    }

    @FXML
    public void ajouterNote() {
        Dialog<Note> dialog = new Dialog<>();
        dialog.setTitle("Ajouter une note");
        dialog.setHeaderText("Sélectionnez l'étudiant et la matière");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        // ComboBox étudiants
        ComboBox<Etudiant> comboEtudiant = new ComboBox<>();
        comboEtudiant.setItems(FXCollections.observableArrayList(etudiantDAO.listerEtudiants()));
        comboEtudiant.setPromptText("Choisir un étudiant");

        // ComboBox matières
        ComboBox<Matiere> comboMatiere = new ComboBox<>();
        comboMatiere.setItems(FXCollections.observableArrayList(matiereDAO.listerMatieres()));
        comboMatiere.setPromptText("Choisir une matière");

        // ComboBox type de note
        ComboBox<String> comboType = new ComboBox<>();
        comboType.getItems().addAll("DS", "Examen", "TP", "Projet", "Rattrapage");
        comboType.setPromptText("Type de note");

        TextField valeurField    = new TextField();
        valeurField.setPromptText("Ex: 14.5  (entre 0 et 20)");

        ComboBox<String> comboSemestre = new ComboBox<>();
        comboSemestre.getItems().addAll("1", "2");
        comboSemestre.setPromptText("Semestre");

        TextField commentaireField = new TextField();
        commentaireField.setPromptText("Commentaire (optionnel)");

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);
        grid.setStyle("-fx-padding: 15;");

        grid.add(new Label("Étudiant:"),    0, 0); grid.add(comboEtudiant,    1, 0);
        grid.add(new Label("Matière:"),     0, 1); grid.add(comboMatiere,     1, 1);
        grid.add(new Label("Type:"),        0, 2); grid.add(comboType,        1, 2);
        grid.add(new Label("Note /20:"),    0, 3); grid.add(valeurField,      1, 3);
        grid.add(new Label("Semestre:"),    0, 4); grid.add(comboSemestre,    1, 4);
        grid.add(new Label("Commentaire:"), 0, 5); grid.add(commentaireField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                if (comboEtudiant.getValue() == null || comboMatiere.getValue() == null
                        || comboType.getValue() == null || valeurField.getText().isEmpty()) {
                    afficherMessage("Veuillez remplir tous les champs obligatoires !");
                    return null;
                }
                double valeur;
                try {
                    valeur = Double.parseDouble(valeurField.getText().trim().replace(",", "."));
                    if (valeur < 0 || valeur > 20) {
                        afficherMessage("La note doit être entre 0 et 20 !");
                        return null;
                    }
                } catch (NumberFormatException ex) {
                    afficherMessage("La note doit être un nombre ! Ex: 14.5");
                    return null;
                }

                Note n = new Note();
                n.setIdEtudiant(comboEtudiant.getValue().getIdEtudiant());
                n.setIdMatiere(comboMatiere.getValue().getIdMatiere());
                n.setTypeNote(comboType.getValue());
                n.setValeur(valeur);
                n.setSemestre(Integer.parseInt(comboSemestre.getValue()));
                n.setDateNote(java.sql.Date.valueOf(java.time.LocalDate.now()));
                n.setCommentaire(commentaireField.getText().trim());
                return n;
            }
            return null;
        });

        Optional<Note> result = dialog.showAndWait();
        if (result.isPresent()) {
            noteDAO.ajouterNote(result.get());
            chargerNotes();
            afficherMessage("Note ajoutée avec succès !");
        }
    }

    @FXML
    public void modifierNote() {
        Note selected = tableNotes.getSelectionModel().getSelectedItem();
        if (selected == null) { afficherMessage("Sélectionnez une note à modifier !"); return; }

        Dialog<Note> dialog = new Dialog<>();
        dialog.setTitle("Modifier note");
        dialog.setHeaderText("Modifier la note sélectionnée");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        ComboBox<String> comboType = new ComboBox<>();
        comboType.getItems().addAll("DS", "Examen", "TP", "Projet", "Rattrapage");
        comboType.setValue(selected.getTypeNote());

        TextField valeurField      = new TextField(String.valueOf(selected.getValeur()));
        ComboBox<String> comboSemestre = new ComboBox<>();
        comboSemestre.getItems().addAll("1", "2");
        comboSemestre.setValue(String.valueOf(selected.getSemestre()));
        TextField commentaireField = new TextField(selected.getCommentaire() != null ? selected.getCommentaire() : "");

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);
        grid.setStyle("-fx-padding: 15;");
        grid.add(new Label("Type:"),        0, 0); grid.add(comboType,        1, 0);
        grid.add(new Label("Note /20:"),    0, 1); grid.add(valeurField,      1, 1);
        grid.add(new Label("Semestre:"),    0, 2); grid.add(comboSemestre,    1, 2);
        grid.add(new Label("Commentaire:"), 0, 3); grid.add(commentaireField, 1, 3);
        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                try {
                    double valeur = Double.parseDouble(valeurField.getText().trim().replace(",", "."));
                    if (valeur < 0 || valeur > 20) { afficherMessage("La note doit être entre 0 et 20 !"); return null; }
                    selected.setTypeNote(comboType.getValue());
                    selected.setValeur(valeur);
                    selected.setSemestre(Integer.parseInt(comboSemestre.getValue()));
                    selected.setCommentaire(commentaireField.getText().trim());
                    return selected;
                } catch (NumberFormatException ex) {
                    afficherMessage("La note doit être un nombre !");
                    return null;
                }
            }
            return null;
        });

        Optional<Note> result = dialog.showAndWait();
        if (result.isPresent()) { noteDAO.modifierNote(result.get()); chargerNotes(); afficherMessage("Note modifiée avec succès !"); }
    }

    @FXML
    public void supprimerNote() {
        Note selected = tableNotes.getSelectionModel().getSelectedItem();
        if (selected == null) { afficherMessage("Sélectionnez une note à supprimer !"); return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation");
        confirm.setContentText("Supprimer cette note de valeur " + selected.getValeur() + " ?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            noteDAO.supprimerNote(selected.getIdNote());
            chargerNotes();
            afficherMessage("Note supprimée avec succès !");
        }
    }

    @FXML
    public void afficherBulletinEtudiant() {
        // Choisir un étudiant
        Dialog<Etudiant> dialogChoix = new Dialog<>();
        dialogChoix.setTitle("Bulletin de notes");
        dialogChoix.setHeaderText("Choisissez un étudiant");
        ButtonType btnVoir = new ButtonType("Voir bulletin", ButtonBar.ButtonData.OK_DONE);
        dialogChoix.getDialogPane().getButtonTypes().addAll(btnVoir, ButtonType.CANCEL);

        ComboBox<Etudiant> comboEtudiant = new ComboBox<>();
        comboEtudiant.setItems(FXCollections.observableArrayList(etudiantDAO.listerEtudiants()));
        comboEtudiant.setPromptText("Choisir un étudiant");
        comboEtudiant.setPrefWidth(300);
        dialogChoix.getDialogPane().setContent(comboEtudiant);

        dialogChoix.setResultConverter(b -> b == btnVoir ? comboEtudiant.getValue() : null);
        Optional<Etudiant> choix = dialogChoix.showAndWait();

        if (choix.isEmpty() || choix.get() == null) return;

        Etudiant etudiant = choix.get();
        List<Note> notes = noteDAO.listerNotesParEtudiant(etudiant.getIdEtudiant());
        double moyenne = noteDAO.calculerMoyenneEtudiant(etudiant.getIdEtudiant());
        String resultat = noteDAO.resultatEtudiant(etudiant.getIdEtudiant());

        // Afficher le bulletin
        Dialog<Void> bulletinDialog = new Dialog<>();
        bulletinDialog.setTitle("Bulletin — " + etudiant.getNom() + " " + etudiant.getPrenom());
        bulletinDialog.setHeaderText("Étudiant : " + etudiant.getNom() + " " + etudiant.getPrenom()
                + "\nMatricule : " + etudiant.getMatricule());
        bulletinDialog.getDialogPane().getButtonTypes().add(new ButtonType("Fermer", ButtonBar.ButtonData.CANCEL_CLOSE));

        TableView<Note> tableBulletin = new TableView<>();
        tableBulletin.setPrefHeight(250); tableBulletin.setPrefWidth(550);

        TableColumn<Note, Integer> colMat  = new TableColumn<>("ID Matière");
        colMat.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));
        TableColumn<Note, String> colType  = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("typeNote"));
        TableColumn<Note, Double> colVal   = new TableColumn<>("Note /20");
        colVal.setCellValueFactory(new PropertyValueFactory<>("valeur"));
        TableColumn<Note, Integer> colSem  = new TableColumn<>("Semestre");
        colSem.setCellValueFactory(new PropertyValueFactory<>("semestre"));
        TableColumn<Note, String> colComm  = new TableColumn<>("Commentaire");
        colComm.setCellValueFactory(new PropertyValueFactory<>("commentaire"));

        tableBulletin.getColumns().addAll(colMat, colType, colVal, colSem, colComm);
        tableBulletin.setItems(FXCollections.observableArrayList(notes));

        // Résumé
        String couleurResultat = resultat.equals("ADMIS") ? "#16a34a" : "#dc2626";
        Label lblMoyenne = new Label(String.format("Moyenne générale : %.2f / 20", moyenne));
        lblMoyenne.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
        Label lblResultat = new Label("Résultat : " + resultat);
        lblResultat.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: " + couleurResultat + ";");

        VBox box = new VBox(12, tableBulletin, lblMoyenne, lblResultat);
        box.setStyle("-fx-padding: 15;");
        bulletinDialog.getDialogPane().setContent(box);
        bulletinDialog.showAndWait();
    }

// ================================================================
// SECTION ABSENCES
// ================================================================

    @FXML
    public void afficherAbsences() {
        titreLabel.setText("Gestion des Absences");
        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        tableAbsences = new TableView<>();
        tableAbsences.setPrefHeight(350);
        styliserTable(tableAbsences);

        TableColumn<Absence, Integer> colId        = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idAbsence"));

        TableColumn<Absence, Integer> colEtudiant  = new TableColumn<>("ID Étudiant");
        colEtudiant.setCellValueFactory(new PropertyValueFactory<>("idEtudiant"));

        TableColumn<Absence, Integer> colMatiere   = new TableColumn<>("ID Matière");
        colMatiere.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Absence, String> colDate       = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateAbsence"));

        TableColumn<Absence, Integer> colHeures    = new TableColumn<>("Heures");
        colHeures.setCellValueFactory(new PropertyValueFactory<>("nombreHeures"));

        TableColumn<Absence, String> colJustif     = new TableColumn<>("Justification");
        colJustif.setCellValueFactory(new PropertyValueFactory<>("justification"));

        TableColumn<Absence, String> colMotif      = new TableColumn<>("Motif");
        colMotif.setCellValueFactory(new PropertyValueFactory<>("motif"));

        tableAbsences.getColumns().addAll(colId, colEtudiant, colMatiere, colDate, colHeures, colJustif, colMotif);

        ObservableList<Absence> listeAbsences = FXCollections.observableArrayList(absenceDAO.listerAbsences());
        tableAbsences.setItems(listeAbsences);

        // Recherche
        TextField rechercheField = new TextField();
        rechercheField.setPromptText("Rechercher par ID étudiant ou justification...");
        styliserChampRecherche(rechercheField);
        rechercheField.textProperty().addListener((obs, oldVal, newVal) -> {
            ObservableList<Absence> resultats = FXCollections.observableArrayList();
            for (Absence a : listeAbsences) {
                if (String.valueOf(a.getIdEtudiant()).contains(newVal)
                        || String.valueOf(a.getIdMatiere()).contains(newVal)
                        || (a.getJustification() != null && a.getJustification().toLowerCase().contains(newVal.toLowerCase()))
                        || (a.getMotif() != null && a.getMotif().toLowerCase().contains(newVal.toLowerCase()))) {
                    resultats.add(a);
                }
            }
            tableAbsences.setItems(resultats);
        });

        Button btnAjouter  = new Button("Ajouter absence");
        Button btnModifier = new Button("Modifier absence");
        Button btnSupprimer= new Button("Supprimer absence");
        Button btnRapport  = new Button("Rapport absences étudiant");

        btnAjouter.setOnAction(e -> ajouterAbsence());
        btnModifier.setOnAction(e -> modifierAbsence());
        btnSupprimer.setOnAction(e -> supprimerAbsence());
        btnRapport.setOnAction(e -> afficherRapportAbsences());

        styliserBouton(btnAjouter,  "#16a34a");
        styliserBouton(btnModifier, "#2563eb");
        styliserBouton(btnSupprimer,"#dc2626");
        styliserBouton(btnRapport,  "#f97316");

        HBox boutons = new HBox(10, btnAjouter, btnModifier, btnSupprimer, btnRapport);
        contentBox.getChildren().addAll(rechercheField, tableAbsences, boutons);
    }

    private void chargerAbsences() {
        tableAbsences.setItems(FXCollections.observableArrayList(absenceDAO.listerAbsences()));
    }

    @FXML
    public void ajouterAbsence() {
        Dialog<Absence> dialog = new Dialog<>();
        dialog.setTitle("Ajouter une absence");
        dialog.setHeaderText("Enregistrer une absence");

        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        ComboBox<Etudiant> comboEtudiant = new ComboBox<>();
        comboEtudiant.setItems(FXCollections.observableArrayList(etudiantDAO.listerEtudiants()));
        comboEtudiant.setPromptText("Choisir un étudiant");

        ComboBox<Matiere> comboMatiere = new ComboBox<>();
        comboMatiere.setItems(FXCollections.observableArrayList(matiereDAO.listerMatieres()));
        comboMatiere.setPromptText("Choisir une matière");

        TextField dateField   = new TextField();
        dateField.setPromptText("dd/MM/yyyy  ex: 15/05/2025");

        TextField heuresField = new TextField("1");
        heuresField.setPromptText("Nombre d'heures");

        ComboBox<String> comboJustif = new ComboBox<>();
        comboJustif.getItems().addAll("justifiee", "non justifiee");
        comboJustif.setValue("non justifiee");

        TextField motifField  = new TextField();
        motifField.setPromptText("Motif (si justifiée)");

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);
        grid.setStyle("-fx-padding: 15;");
        grid.add(new Label("Étudiant:"),      0, 0); grid.add(comboEtudiant, 1, 0);
        grid.add(new Label("Matière:"),       0, 1); grid.add(comboMatiere,  1, 1);
        grid.add(new Label("Date:"),          0, 2); grid.add(dateField,     1, 2);
        grid.add(new Label("Heures:"),        0, 3); grid.add(heuresField,   1, 3);
        grid.add(new Label("Justification:"), 0, 4); grid.add(comboJustif,  1, 4);
        grid.add(new Label("Motif:"),         0, 5); grid.add(motifField,    1, 5);
        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                if (comboEtudiant.getValue() == null || comboMatiere.getValue() == null) {
                    afficherMessage("Veuillez sélectionner un étudiant et une matière !");
                    return null;
                }
                java.sql.Date dateAbsence;
                try {
                    java.time.LocalDate ld = java.time.LocalDate.parse(dateField.getText().trim(),
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    dateAbsence = java.sql.Date.valueOf(ld);
                } catch (Exception ex) {
                    afficherMessage("Format de date invalide ! Utilisez : dd/MM/yyyy");
                    return null;
                }

                Absence a = new Absence();
                a.setIdEtudiant(comboEtudiant.getValue().getIdEtudiant());
                a.setIdMatiere(comboMatiere.getValue().getIdMatiere());
                a.setDateAbsence(dateAbsence);
                a.setNombreHeures(Integer.parseInt(heuresField.getText().trim()));
                a.setJustification(comboJustif.getValue());
                a.setMotif(motifField.getText().trim());
                return a;
            }
            return null;
        });

        Optional<Absence> result = dialog.showAndWait();
        if (result.isPresent()) {
            absenceDAO.ajouterAbsence(result.get());
            chargerAbsences();
            afficherMessage("Absence ajoutée avec succès !");
        }
    }

    @FXML
    public void modifierAbsence() {
        Absence selected = tableAbsences.getSelectionModel().getSelectedItem();
        if (selected == null) { afficherMessage("Sélectionnez une absence à modifier !"); return; }

        Dialog<Absence> dialog = new Dialog<>();
        dialog.setTitle("Modifier absence");
        ButtonType btnEnregistrer = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnregistrer, ButtonType.CANCEL);

        TextField heuresField    = new TextField(String.valueOf(selected.getNombreHeures()));
        ComboBox<String> comboJustif = new ComboBox<>();
        comboJustif.getItems().addAll("justifiee", "non justifiee");
        comboJustif.setValue(selected.getJustification());
        TextField motifField     = new TextField(selected.getMotif() != null ? selected.getMotif() : "");

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);
        grid.add(new Label("Heures:"),        0, 0); grid.add(heuresField,  1, 0);
        grid.add(new Label("Justification:"), 0, 1); grid.add(comboJustif, 1, 1);
        grid.add(new Label("Motif:"),         0, 2); grid.add(motifField,   1, 2);
        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == btnEnregistrer) {
                selected.setNombreHeures(Integer.parseInt(heuresField.getText().trim()));
                selected.setJustification(comboJustif.getValue());
                selected.setMotif(motifField.getText().trim());
                return selected;
            }
            return null;
        });

        Optional<Absence> result = dialog.showAndWait();
        if (result.isPresent()) { absenceDAO.modifierAbsence(result.get()); chargerAbsences(); afficherMessage("Absence modifiée avec succès !"); }
    }

    @FXML
    public void supprimerAbsence() {
        Absence selected = tableAbsences.getSelectionModel().getSelectedItem();
        if (selected == null) { afficherMessage("Sélectionnez une absence à supprimer !"); return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setContentText("Supprimer cette absence ?");
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            absenceDAO.supprimerAbsence(selected.getIdAbsence());
            chargerAbsences();
            afficherMessage("Absence supprimée avec succès !");
        }
    }

    @FXML
    public void afficherRapportAbsences() {
        Dialog<Etudiant> dialogChoix = new Dialog<>();
        dialogChoix.setTitle("Rapport absences");
        dialogChoix.setHeaderText("Choisissez un étudiant");
        ButtonType btnVoir = new ButtonType("Voir rapport", ButtonBar.ButtonData.OK_DONE);
        dialogChoix.getDialogPane().getButtonTypes().addAll(btnVoir, ButtonType.CANCEL);

        ComboBox<Etudiant> comboEtudiant = new ComboBox<>();
        comboEtudiant.setItems(FXCollections.observableArrayList(etudiantDAO.listerEtudiants()));
        comboEtudiant.setPromptText("Choisir un étudiant");
        comboEtudiant.setPrefWidth(300);
        dialogChoix.getDialogPane().setContent(comboEtudiant);
        dialogChoix.setResultConverter(b -> b == btnVoir ? comboEtudiant.getValue() : null);

        Optional<Etudiant> choix = dialogChoix.showAndWait();
        if (choix.isEmpty() || choix.get() == null) return;

        Etudiant etudiant = choix.get();
        List<Absence> absences = absenceDAO.listerAbsencesParEtudiant(etudiant.getIdEtudiant());
        int totalHeures = absenceDAO.calculerTotalAbsencesEtudiant(etudiant.getIdEtudiant());

        String alerte;
        String couleur;
        if (totalHeures >= 20) {
            alerte = "⚠️ CRITIQUE — Risque d'exclusion !";
            couleur = "#dc2626";
        } else if (totalHeures >= 10) {
            alerte = "⚠️ ATTENTION — Absences élevées";
            couleur = "#f97316";
        } else {
            alerte = "✅ Situation normale";
            couleur = "#16a34a";
        }

        Dialog<Void> rapport = new Dialog<>();
        rapport.setTitle("Rapport absences — " + etudiant.getNom() + " " + etudiant.getPrenom());
        rapport.setHeaderText("Étudiant : " + etudiant.getNom() + " " + etudiant.getPrenom()
                + "\nMatricule : " + etudiant.getMatricule());
        rapport.getDialogPane().getButtonTypes().add(new ButtonType("Fermer", ButtonBar.ButtonData.CANCEL_CLOSE));

        TableView<Absence> tableRapport = new TableView<>();
        tableRapport.setPrefHeight(220); tableRapport.setPrefWidth(550);

        TableColumn<Absence, String> colDate  = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateAbsence"));
        TableColumn<Absence, Integer> colMat  = new TableColumn<>("ID Matière");
        colMat.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));
        TableColumn<Absence, Integer> colH    = new TableColumn<>("Heures");
        colH.setCellValueFactory(new PropertyValueFactory<>("nombreHeures"));
        TableColumn<Absence, String> colJust  = new TableColumn<>("Justification");
        colJust.setCellValueFactory(new PropertyValueFactory<>("justification"));
        TableColumn<Absence, String> colMotif = new TableColumn<>("Motif");
        colMotif.setCellValueFactory(new PropertyValueFactory<>("motif"));

        tableRapport.getColumns().addAll(colDate, colMat, colH, colJust, colMotif);
        tableRapport.setItems(FXCollections.observableArrayList(absences));

        Label lblTotal  = new Label("Total heures d'absence : " + totalHeures + " h");
        lblTotal.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label lblAlerte = new Label(alerte);
        lblAlerte.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: " + couleur + ";");

        VBox box = new VBox(12, tableRapport, lblTotal, lblAlerte);
        box.setStyle("-fx-padding: 15;");
        rapport.getDialogPane().setContent(box);
        rapport.showAndWait();
    }


}