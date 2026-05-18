import Crud.UtilisateurDAO;
import Model.Utilisateur;

public class TestLog {
    public static void main(String[] args) {

        UtilisateurDAO dao = new UtilisateurDAO();

        Utilisateur u = dao.seConnecter("admin", "admin123");

        if (u != null) {
            System.out.println("Connexion reussie.");
            System.out.println(u);
        } else {
            System.out.println("Login ou mot de passe incorrect.");
        }
    }
}