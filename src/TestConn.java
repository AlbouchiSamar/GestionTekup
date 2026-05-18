import Connexion.ConnexionDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConn {
    public static void main(String[] args) {

        try {
            Connection conn = ConnexionDB.getConnexion();

            if (conn == null) {
                System.out.println("Connexion echouee.");
                return;
            }

            System.out.println("Connexion reussie entre Java et MySQL.");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW TABLES");

            System.out.println("Liste des tables :");

            while (rs.next()) {
                System.out.println("- " + rs.getString(1));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Erreur lors du test de connexion.");
            e.printStackTrace();
        }
    }
}