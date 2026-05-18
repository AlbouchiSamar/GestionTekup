package Controller;

import Crud.AbsenceDAO;
import Crud.EtudiantDAO;
import Crud.NoteDAO;
import Model.Absence;
import Model.Etudiant;
import Model.Note;
import Model.Utilisateur;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class EtudiantController {

    @FXML
    private VBox contentBox;

    @FXML
    private Label titreLabel;

    private EtudiantDAO etudiantDAO = new EtudiantDAO();
    private NoteDAO noteDAO = new NoteDAO();

    private TableView<Etudiant> tableEtudiants;
    private AbsenceDAO absenceDAO = new AbsenceDAO();

    private Utilisateur utilisateurConnecte;
    private Etudiant etudiantConnecte;

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;

        etudiantConnecte = etudiantDAO.getEtudiantByUtilisateurId(
                utilisateurConnecte.getidUtilisateur()
        );

        afficherProfil();
    }

    @FXML
    public void afficherProfil() {
        titreLabel.setText("Mon profil");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (etudiantConnecte != null) {

            double moyenne = noteDAO.calculerMoyenneEtudiant(etudiantConnecte.getIdEtudiant());
            String resultat = noteDAO.resultatEtudiant(etudiantConnecte.getIdEtudiant());
            int totalAbsences = absenceDAO.calculerTotalAbsencesEtudiant(etudiantConnecte.getIdEtudiant());

            Label subtitle = new Label("Bienvenue dans votre espace personnel");
            subtitle.getStyleClass().add("page-subtitle");

            VBox profilCard = new VBox(14);
            profilCard.getStyleClass().add("profile-card");
            profilCard.setPrefWidth(650);

            Label nomComplet = new Label(etudiantConnecte.getNom() + " " + etudiantConnecte.getPrenom());
            nomComplet.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

            Label matricule = new Label("Matricule : " + etudiantConnecte.getMatricule());
            Label email = new Label("Email : " + etudiantConnecte.getEmail());
            Label telephone = new Label("Téléphone : " + etudiantConnecte.getTelephone());
            Label statut = new Label("Statut : " + etudiantConnecte.getStatut());

            matricule.getStyleClass().add("card-text");
            email.getStyleClass().add("card-text");
            telephone.getStyleClass().add("card-text");
            statut.getStyleClass().add("card-text");

            profilCard.getChildren().addAll(nomComplet, matricule, email, telephone, statut);

            HBox stats = new HBox(18);

            VBox moyenneCard = creerCarteStatEtudiant("Moyenne", String.format("%.2f", moyenne) + " / 20", "Moyenne générale", "stat-card-blue");
            VBox resultatCard = creerCarteStatEtudiant("Résultat", resultat, "Statut académique", "stat-card-green");
            VBox absenceCard = creerCarteStatEtudiant("Absences", totalAbsences + " h", "Total des heures", "stat-card-orange");

            stats.getChildren().addAll(moyenneCard, resultatCard, absenceCard);

            contentBox.getChildren().addAll(subtitle, profilCard, stats);
        }
    }
    private VBox creerCarteStatEtudiant(String titre, String valeur, String sousTitre, String styleClass) {
        VBox card = new VBox(8);
        card.setPrefWidth(210);
        card.setPrefHeight(135);
        card.getStyleClass().add(styleClass);

        Label titreLabel = new Label(titre);
        titreLabel.getStyleClass().add("stat-title");

        Label valeurLabel = new Label(valeur);
        valeurLabel.getStyleClass().add("stat-number");

        Label sousTitreLabel = new Label(sousTitre);
        sousTitreLabel.getStyleClass().add("stat-subtitle");

        card.getChildren().addAll(titreLabel, valeurLabel, sousTitreLabel);

        return card;
    }
    @FXML
    public void afficherNotes() {
        titreLabel.setText("Mes notes");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (etudiantConnecte == null) {
            Label erreur = new Label("Aucun étudiant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        double moyenne = noteDAO.calculerMoyenneEtudiant(etudiantConnecte.getIdEtudiant());
        String resultat = noteDAO.resultatEtudiant(etudiantConnecte.getIdEtudiant());

        Label subtitle = new Label("Consultez vos notes, votre moyenne générale et votre résultat académique.");
        subtitle.getStyleClass().add("page-subtitle");

        HBox stats = new HBox(18);

        VBox moyenneCard = creerCarteStatEtudiant(
                "Moyenne",
                String.format("%.2f", moyenne) + " / 20",
                "Moyenne générale",
                "stat-card-blue"
        );

        VBox resultatCard = creerCarteStatEtudiant(
                "Résultat",
                resultat,
                "Statut académique",
                resultat.equalsIgnoreCase("ADMIS") ? "stat-card-green" : "stat-card-orange"
        );

        stats.getChildren().addAll(moyenneCard, resultatCard);

        TableView<Note> tableNotes = new TableView<>();
        tableNotes.setPlaceholder(new Label("Aucune note trouvée."));
        tableNotes.setPrefWidth(760);
        tableNotes.setPrefHeight(360);

        TableColumn<Note, Integer> colMatiere = new TableColumn<>("ID Matière");
        colMatiere.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Note, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("typeNote"));

        TableColumn<Note, Double> colValeur = new TableColumn<>("Note");
        colValeur.setCellValueFactory(new PropertyValueFactory<>("valeur"));

        TableColumn<Note, Integer> colSemestre = new TableColumn<>("Semestre");
        colSemestre.setCellValueFactory(new PropertyValueFactory<>("semestre"));

        TableColumn<Note, String> colCommentaire = new TableColumn<>("Commentaire");
        colCommentaire.setCellValueFactory(new PropertyValueFactory<>("commentaire"));

        tableNotes.getColumns().addAll(colMatiere, colType, colValeur, colSemestre, colCommentaire);

        tableNotes.setItems(
                FXCollections.observableArrayList(
                        noteDAO.listerNotesParEtudiant(etudiantConnecte.getIdEtudiant())
                )
        );

        contentBox.getChildren().addAll(subtitle, stats, tableNotes);
    }
    @FXML
    public void afficherAbsences() {
        titreLabel.setText("Mes absences");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (etudiantConnecte == null) {
            Label erreur = new Label("Aucun étudiant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        int totalAbsences = absenceDAO.calculerTotalAbsencesEtudiant(etudiantConnecte.getIdEtudiant());

        String statutAbsence;
        String styleCarte;

        if (totalAbsences >= 20) {
            statutAbsence = "Critique";
            styleCarte = "stat-card-orange";
        } else if (totalAbsences >= 10) {
            statutAbsence = "Alerte";
            styleCarte = "stat-card-orange";
        } else {
            statutAbsence = "Normal";
            styleCarte = "stat-card-green";
        }

        Label subtitle = new Label("Consultez vos absences et suivez votre situation de présence.");
        subtitle.getStyleClass().add("page-subtitle");

        HBox stats = new HBox(18);

        VBox totalCard = creerCarteStatEtudiant(
                "Absences",
                totalAbsences + " h",
                "Total des heures",
                "stat-card-orange"
        );

        VBox statutCard = creerCarteStatEtudiant(
                "Statut",
                statutAbsence,
                "Suivi de présence",
                styleCarte
        );

        stats.getChildren().addAll(totalCard, statutCard);

        TableView<Absence> tableAbsences = new TableView<>();
        tableAbsences.setPlaceholder(new Label("Aucune absence trouvée."));
        tableAbsences.setPrefWidth(760);
        tableAbsences.setPrefHeight(360);

        TableColumn<Absence, Integer> colMatiere = new TableColumn<>("ID Matière");
        colMatiere.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Absence, String> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateAbsence"));

        TableColumn<Absence, Integer> colHeures = new TableColumn<>("Nombre heures");
        colHeures.setCellValueFactory(new PropertyValueFactory<>("nombreHeures"));

        TableColumn<Absence, String> colJustification = new TableColumn<>("Justification");
        colJustification.setCellValueFactory(new PropertyValueFactory<>("justification"));

        TableColumn<Absence, String> colMotif = new TableColumn<>("Motif");
        colMotif.setCellValueFactory(new PropertyValueFactory<>("motif"));

        tableAbsences.getColumns().addAll(
                colMatiere, colDate, colHeures, colJustification, colMotif
        );

        tableAbsences.setItems(
                FXCollections.observableArrayList(
                        absenceDAO.listerAbsencesParEtudiant(etudiantConnecte.getIdEtudiant())
                )
        );

        contentBox.getChildren().addAll(subtitle, stats, tableAbsences);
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
}