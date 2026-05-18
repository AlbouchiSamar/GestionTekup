package Crud;

import Connexion.ConnexionDB;
import Model.Classe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



public class ClasseDAO {

    public List<Classe> listerClasses() {
        List<Classe> liste = new ArrayList<>();
        String sql = "SELECT * FROM classes";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Classe c = new Classe();
                c.setIdClasse(rs.getInt("id_classe"));
                c.setCodeClasse(rs.getString("code_classe"));
                c.setNomClasse(rs.getString("nom_classe"));
                c.setNiveau(rs.getString("niveau"));
                c.setCapacite(rs.getInt("capacite"));

                liste.add(c);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des classes.");
            e.printStackTrace();
        }

        return liste;
    }

    public Classe chercherClasseParId(int id) {
        Classe c = null;
        String sql = "SELECT * FROM classes WHERE id_classe = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Classe();
                c.setIdClasse(rs.getInt("id_classe"));
                c.setCodeClasse(rs.getString("code_classe"));
                c.setNomClasse(rs.getString("nom_classe"));
                c.setNiveau(rs.getString("niveau"));
                c.setCapacite(rs.getInt("capacite"));
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche de la classe.");
            e.printStackTrace();
        }

        return c;
    }

    public void ajouterClasse(Classe c) {
        String sql = "INSERT INTO classes (code_classe, nom_classe, niveau, capacite) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCodeClasse());
            ps.setString(2, c.getNomClasse());
            ps.setString(3, c.getNiveau());
            ps.setInt(4, c.getCapacite());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Classe ajoutee avec succes.");
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout de la classe.");
            e.printStackTrace();
        }
    }

    public void modifierClasse(Classe c) {
        String sql = "UPDATE classes SET code_classe = ?, nom_classe = ?, niveau = ?, capacite = ? WHERE id_classe = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCodeClasse());
            ps.setString(2, c.getNomClasse());
            ps.setString(3, c.getNiveau());
            ps.setInt(4, c.getCapacite());
            ps.setInt(5, c.getIdClasse());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Classe modifiee avec succes.");
            } else {
                System.out.println("Aucune classe trouvee avec cet id.");
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de la modification de la classe.");
            e.printStackTrace();
        }
    }

    public void supprimerClasse(int id) {
        String sql = "DELETE FROM classes WHERE id_classe = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Classe supprimee avec succes.");
            } else {
                System.out.println("Aucune classe trouvee avec cet id.");
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression de la classe.");
            e.printStackTrace();
        }
    }


}
