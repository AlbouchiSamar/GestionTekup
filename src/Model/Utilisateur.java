package Model;

public class Utilisateur {

     int idUtilisateur;
     String username;
     String password;
     String role;
     String statut;

    public Utilisateur() {
    }



    public Utilisateur(int idUtilisateur, String username, String password, String role, String statut) {
        this.idUtilisateur= idUtilisateur;
        this.username= username;
        this.password= password;
        this.role= role;
        this.statut= statut;
    }

    public int getidUtilisateur() {
        return idUtilisateur;
    }


    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getStatut() {
        return statut;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur= idUtilisateur;
    }

    public void setUsername(String username) {
        this.username= username;
    }

    public void setPassword(String password) {
        this.password=password;
    }

    public void setRole(String role) {
        this.role=role;
    }

    public void setStatut(String statut) {
        this.statut=statut;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "idUtilisateur=" + idUtilisateur +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}