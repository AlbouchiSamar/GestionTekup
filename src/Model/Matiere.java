package Model;

public class Matiere {

    int idMatiere;
    String codeMatiere;
    String nomMatiere;
    double coefficient;
    int semestre;
    int volumeHoraire;
    int idEnseignant;

    public Matiere() {
    }

    public Matiere(int idMatiere, String codeMatiere, String nomMatiere, double coefficient,
                   int semestre, int volumeHoraire, int idEnseignant) {
        this.idMatiere = idMatiere;
        this.codeMatiere = codeMatiere;
        this.nomMatiere = nomMatiere;
        this.coefficient = coefficient;
        this.semestre = semestre;
        this.volumeHoraire = volumeHoraire;
        this.idEnseignant = idEnseignant;
    }

    public int getIdMatiere() {
        return idMatiere;
    }

    public String getCodeMatiere() {
        return codeMatiere;
    }

    public String getNomMatiere() {
        return nomMatiere;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public int getSemestre() {
        return semestre;
    }

    public int getVolumeHoraire() {
        return volumeHoraire;
    }

    public int getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }

    public void setCodeMatiere(String codeMatiere) {
        this.codeMatiere = codeMatiere;
    }

    public void setNomMatiere(String nomMatiere) {
        this.nomMatiere = nomMatiere;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public void setVolumeHoraire(int volumeHoraire) {
        this.volumeHoraire = volumeHoraire;
    }

    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant = idEnseignant;
    }

    @Override
    public String toString() {
        return codeMatiere + " — " + nomMatiere;
    }

}
