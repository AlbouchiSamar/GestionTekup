package Model;

import java.sql.Date;

public class Note {

    int idNote;
    int idEtudiant;
    int idMatiere;
    String typeNote;
    double valeur;
    int semestre;
    Date dateNote;
    String commentaire;

    public Note() {
    }

    public Note(int idNote, int idEtudiant, int idMatiere, String typeNote,
                double valeur, int semestre, Date dateNote, String commentaire) {
        this.idNote = idNote;
        this.idEtudiant = idEtudiant;
        this.idMatiere = idMatiere;
        this.typeNote = typeNote;
        this.valeur = valeur;
        this.semestre = semestre;
        this.dateNote = dateNote;
        this.commentaire = commentaire;
    }

    public int getIdNote() {
        return idNote;
    }

    public int getIdEtudiant() {
        return idEtudiant;
    }

    public int getIdMatiere() {
        return idMatiere;
    }

    public String getTypeNote() {
        return typeNote;
    }

    public double getValeur() {
        return valeur;
    }

    public int getSemestre() {
        return semestre;
    }

    public Date getDateNote() {
        return dateNote;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setIdNote(int idNote) {
        this.idNote = idNote;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }

    public void setTypeNote(String typeNote) {
        this.typeNote = typeNote;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public void setDateNote(Date dateNote) {
        this.dateNote = dateNote;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    @Override
    public String toString() {
        return "Note{" +
                "idNote=" + idNote +
                ", idEtudiant=" + idEtudiant +
                ", idMatiere=" + idMatiere +
                ", typeNote='" + typeNote + '\'' +
                ", valeur=" + valeur +
                ", semestre=" + semestre +
                ", dateNote=" + dateNote +
                ", commentaire='" + commentaire + '\'' +
                '}';
    }

}
