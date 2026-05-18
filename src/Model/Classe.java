package Model;

public class Classe {

    int idClasse;
    String codeClasse;
    String nomClasse;
    String niveau;
    int capacite;

    public Classe() {
    }

    public Classe(int idClasse, String codeClasse, String nomClasse, String niveau, int capacite) {
        this.idClasse = idClasse;
        this.codeClasse = codeClasse;
        this.nomClasse = nomClasse;
        this.niveau = niveau;
        this.capacite = capacite;
    }

    public int getIdClasse() {
        return idClasse;
    }

    public String getCodeClasse() {
        return codeClasse;
    }

    public String getNomClasse() {
        return nomClasse;
    }

    public String getNiveau() {
        return niveau;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }

    public void setCodeClasse(String codeClasse) {
        this.codeClasse = codeClasse;
    }

    public void setNomClasse(String nomClasse) {
        this.nomClasse = nomClasse;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    @Override
    public String toString() {
        return codeClasse + " — " + nomClasse;
    }

}
