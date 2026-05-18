package Model;

import java.sql.Date;

public class Inscription {

    int idInscription;
    int idEtudiant;
    int idClasse;
    String anneeUniversitaire;
    Date dateInscription;
    String statut;

    public Inscription() {
    }

    public Inscription(int idInscription, int idEtudiant, int idClasse,
                       String anneeUniversitaire, Date dateInscription, String statut) {
        this.idInscription = idInscription;
        this.idEtudiant = idEtudiant;
        this.idClasse = idClasse;
        this.anneeUniversitaire = anneeUniversitaire;
        this.dateInscription = dateInscription;
        this.statut = statut;
    }

    public int getIdInscription() {
        return idInscription;
    }

    public int getIdEtudiant() {
        return idEtudiant;
    }

    public int getIdClasse() {
        return idClasse;
    }

    public String getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public Date getDateInscription() {
        return dateInscription;
    }

    public String getStatut() {
        return statut;
    }

    public void setIdInscription(int idInscription) {
        this.idInscription = idInscription;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }

    public void setAnneeUniversitaire(String anneeUniversitaire) {
        this.anneeUniversitaire = anneeUniversitaire;
    }

    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "Inscription{" +
                "idInscription=" + idInscription +
                ", idEtudiant=" + idEtudiant +
                ", idClasse=" + idClasse +
                ", anneeUniversitaire='" + anneeUniversitaire + '\'' +
                ", dateInscription=" + dateInscription +
                ", statut='" + statut + '\'' +
                '}';
    }
}
