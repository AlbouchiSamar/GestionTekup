package Controller;

import Crud.AbsenceDAO;
import Crud.EnseignantDAO;
import Crud.EtudiantDAO;
import Crud.MatiereDAO;
import Model.Enseignant;
import Model.Etudiant;
import Model.Matiere;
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

import java.util.List;

public class EnseignantController {

    @FXML
    private VBox contentBox;

    @FXML
    private Label titreLabel;

    private Utilisateur utilisateurConnecte;
    private Enseignant enseignantConnecte;

    private EnseignantDAO enseignantDAO = new EnseignantDAO();
    private MatiereDAO matiereDAO = new MatiereDAO();
    private EtudiantDAO etudiantDAO = new EtudiantDAO();
    private AbsenceDAO absenceDAO = new AbsenceDAO();

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;

        // On va ajouter cette méthode dans EnseignantDAO juste après
        enseignantConnecte = enseignantDAO.getEnseignantByUtilisateurId(
                utilisateurConnecte.getidUtilisateur()
        );

        afficherProfil();
    }

    @FXML
    public void afficherProfil() {
        titreLabel.setText("Mon profil");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (enseignantConnecte == null) {
            Label erreur = new Label("Aucun enseignant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        int totalMatieres = matiereDAO.listerMatieresParEnseignant(
                enseignantConnecte.getIdEnseignant()
        ).size();

        int totalEtudiants = etudiantDAO.listerEtudiantsParEnseignant(
                enseignantConnecte.getIdEnseignant()
        ).size();

        int totalAbsences = absenceDAO.calculerTotalAbsencesParEnseignant(
                enseignantConnecte.getIdEnseignant()
        );

        Label subtitle = new Label("Bienvenue dans votre espace pédagogique");
        subtitle.getStyleClass().add("page-subtitle");

        VBox profilCard = new VBox(14);
        profilCard.getStyleClass().add("profile-card");
        profilCard.setPrefWidth(650);

        Label nomComplet = new Label(enseignantConnecte.getNom() + " " + enseignantConnecte.getPrenom());
        nomComplet.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

        Label matricule = new Label("Matricule : " + enseignantConnecte.getMatriculeEnseignant());
        Label email = new Label("Email : " + enseignantConnecte.getEmail());
        Label telephone = new Label("Téléphone : " + enseignantConnecte.getTelephone());
        Label specialite = new Label("Spécialité : " + enseignantConnecte.getSpecialite());
        Label statut = new Label("Statut : " + enseignantConnecte.getStatut());

        matricule.getStyleClass().add("card-text");
        email.getStyleClass().add("card-text");
        telephone.getStyleClass().add("card-text");
        specialite.getStyleClass().add("card-text");
        statut.getStyleClass().add("card-text");

        profilCard.getChildren().addAll(nomComplet, matricule, email, telephone, specialite, statut);

        HBox stats = new HBox(18);

        VBox matieresCard = creerCarteStatEnseignant("Matières", String.valueOf(totalMatieres), "Modules enseignés", "stat-card-blue");
        VBox etudiantsCard = creerCarteStatEnseignant("Étudiants", String.valueOf(totalEtudiants), "Étudiants liés", "stat-card-green");
        VBox absencesCard = creerCarteStatEnseignant("Absences", totalAbsences + " h", "Total des heures", "stat-card-orange");

        stats.getChildren().addAll(matieresCard, etudiantsCard, absencesCard);

        contentBox.getChildren().addAll(subtitle, profilCard, stats);
    }

    @FXML
    public void afficherMatieres() {
        titreLabel.setText("Mes matières");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (enseignantConnecte == null) {
            Label erreur = new Label("Aucun enseignant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        Label subtitle = new Label("Liste des matières qui vous sont affectées.");
        subtitle.getStyleClass().add("page-subtitle");

        TableView<Matiere> table = new TableView<>();
        table.setPlaceholder(new Label("Aucune matière trouvée."));
        table.setPrefWidth(760);
        table.setPrefHeight(380);

        TableColumn<Matiere, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));

        TableColumn<Matiere, String> colCode = new TableColumn<>("Code");
        colCode.setCellValueFactory(new PropertyValueFactory<>("codeMatiere"));

        TableColumn<Matiere, String> colNom = new TableColumn<>("Matière");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomMatiere"));

        TableColumn<Matiere, Double> colCoef = new TableColumn<>("Coefficient");
        colCoef.setCellValueFactory(new PropertyValueFactory<>("coefficient"));

        TableColumn<Matiere, Integer> colSemestre = new TableColumn<>("Semestre");
        colSemestre.setCellValueFactory(new PropertyValueFactory<>("semestre"));

        table.getColumns().addAll(colId, colCode, colNom, colCoef, colSemestre);

        table.setItems(
                FXCollections.observableArrayList(
                        matiereDAO.listerMatieresParEnseignant(enseignantConnecte.getIdEnseignant())
                )
        );

        contentBox.getChildren().addAll(subtitle, table);
    }

    @FXML
    public void afficherEtudiants() {
        titreLabel.setText("Mes étudiants");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (enseignantConnecte == null) {
            Label erreur = new Label("Aucun enseignant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        Label subtitle = new Label("Étudiants liés à vos matières.");
        subtitle.getStyleClass().add("page-subtitle");

        List<Etudiant> liste = etudiantDAO.listerEtudiantsParEnseignant(
                enseignantConnecte.getIdEnseignant()
        );

        TableView<Etudiant> table = new TableView<>();
        table.setPlaceholder(new Label("Aucun étudiant lié trouvé."));
        table.setPrefWidth(780);
        table.setPrefHeight(380);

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
        table.setItems(FXCollections.observableArrayList(liste));

        contentBox.getChildren().addAll(subtitle, table);
    }

    @FXML
    public void afficherAbsences() {
        titreLabel.setText("Absences");

        contentBox.getChildren().clear();
        contentBox.getChildren().add(titreLabel);

        if (enseignantConnecte == null) {
            Label erreur = new Label("Aucun enseignant connecté.");
            erreur.getStyleClass().add("card-text");
            contentBox.getChildren().add(erreur);
            return;
        }

        int totalAbsences = absenceDAO.calculerTotalAbsencesParEnseignant(
                enseignantConnecte.getIdEnseignant()
        );

        Label subtitle = new Label("Total des absences liées à vos matières.");
        subtitle.getStyleClass().add("page-subtitle");

        HBox stats = new HBox(18);

        VBox absencesCard = creerCarteStatEnseignant(
                "Absences",
                totalAbsences + " h",
                "Total des heures",
                "stat-card-orange"
        );

        stats.getChildren().add(absencesCard);

        contentBox.getChildren().addAll(subtitle, stats);
    }

    private VBox creerCarteStatEnseignant(String titre, String valeur, String sousTitre, String styleClass) {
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