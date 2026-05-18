package Model;

import java.sql.Date;

public class Absence {

    int idAbsence;
    int idEtudiant;
    int idMatiere;
    Date dateAbsence;
    int nombreHeures;
    String justification;
    String motif;

    public Absence() {
    }

    public Absence(int idAbsence, int idEtudiant, int idMatiere, Date dateAbsence,
                   int nombreHeures, String justification, String motif) {
        this.idAbsence = idAbsence;
        this.idEtudiant = idEtudiant;
        this.idMatiere = idMatiere;
        this.dateAbsence = dateAbsence;
        this.nombreHeures = nombreHeures;
        this.justification = justification;
        this.motif = motif;
    }

    public int getIdAbsence() {
        return idAbsence;
    }

    public int getIdEtudiant() {
        return idEtudiant;
    }

    public int getIdMatiere() {
        return idMatiere;
    }

    public Date getDateAbsence() {
        return dateAbsence;
    }

    public int getNombreHeures() {
        return nombreHeures;
    }

    public String getJustification() {
        return justification;
    }

    public String getMotif() {
        return motif;
    }

    public void setIdAbsence(int idAbsence) {
        this.idAbsence = idAbsence;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }

    public void setDateAbsence(Date dateAbsence) {
        this.dateAbsence = dateAbsence;
    }

    public void setNombreHeures(int nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
    @Override
    public String toString() {
        return "Absence{" +
                "idAbsence=" + idAbsence +
                ", idEtudiant=" + idEtudiant +
                ", idMatiere=" + idMatiere +
                ", dateAbsence=" + dateAbsence +
                ", nombreHeures=" + nombreHeures +
                ", justification='" + justification + '\'' +
                ", motif='" + motif + '\'' +
                '}';
    }

    public void setJustifiee(boolean justifiee) {
    }
}
