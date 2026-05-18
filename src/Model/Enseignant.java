package Model;

public class Enseignant {
    int idEnseignant;
    int idUtilisateur;
    String matriculeEnseignant;
    String nom;
    String prenom;
    String email;
    String telephone;
    String specialite;
    String statut;

    public Enseignant() {
    }
    public Enseignant(int idEnseignant, int idUtilisateur, String matriculeEnseignant,
                      String nom, String prenom, String email,
                      String telephone, String specialite, String statut) {

        this.idEnseignant = idEnseignant;
        this.idUtilisateur = idUtilisateur;
        this.matriculeEnseignant = matriculeEnseignant;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.specialite = specialite;
        this.statut = statut;
    }
    public int getIdEnseignant() {
        return idEnseignant;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public String getMatriculeEnseignant() {
        return matriculeEnseignant;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getSpecialite() {
        return specialite;   // retourne la matière wala  domaine de l'enseignant
    }

    public String getStatut() {
        return statut;
    }



    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant=idEnseignant;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur=idUtilisateur;
    }

    public void setMatriculeEnseignant(String matriculeEnseignant) {
        this.matriculeEnseignant=matriculeEnseignant;
    }

    public void setNom(String nom) {
        this.nom=nom;
    }

    public void setPrenom(String prenom) {
        this.prenom=prenom;
    }

    public void setEmail(String email) {
        this.email=email;
    }

    public void setTelephone(String telephone) {
        this.telephone=telephone;
    }

    public void setSpecialite(String specialite) {
        this.specialite=specialite;
    }

    public void setStatut(String statut) {
        this.statut=statut;
    }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}
