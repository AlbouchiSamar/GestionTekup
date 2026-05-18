package Model;

import java.sql.Date;

public class Etudiant {

    int idEtudiant;
    int idUtilisateur;
    String matricule;
    String nom;
    String prenom;
    String sexe;
    Date dateNaissance;  // on utilise Date de java.sql car on travaille avec une base de données
    String email;
    String telephone;
    String adresse;
    String statut;       // ex:actif ou inactif


    public Etudiant() {
    }

    public Etudiant(int idEtudiant, int idUtilisateur, String matricule, String nom, String prenom,
                    String sexe, Date dateNaissance, String email, String telephone,
                    String adresse, String statut) {

        this.idEtudiant = idEtudiant;
        this.idUtilisateur = idUtilisateur;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.adresse = adresse;
        this.statut = statut;
    }

    //getters

    public int getIdEtudiant() {
        return idEtudiant;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getStatut() {
        return statut;
    }

    // setters

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return matricule + " — " + nom + " " + prenom;
    }

}
