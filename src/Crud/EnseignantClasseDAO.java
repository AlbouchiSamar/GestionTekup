package Crud;

import Connexion.ConnexionDB;
import Model.Classe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EnseignantClasseDAO {

    // Affecter un enseignant à une classe
    public void ajouterAffectation(int idEnseignant, int idClasse) {
        String sql = "INSERT IGNORE INTO enseignant_classe (id_enseignant, id_classe) VALUES (?, ?)";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ps.setInt(2, idClasse);
            ps.executeUpdate();
            System.out.println("Affectation ajoutée avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout de l'affectation.");
            e.printStackTrace();
        }
    }

    // Supprimer une affectation enseignant-classe
    public void supprimerAffectation(int idEnseignant, int idClasse) {
        String sql = "DELETE FROM enseignant_classe WHERE id_enseignant = ? AND id_classe = ?";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ps.setInt(2, idClasse);
            ps.executeUpdate();
            System.out.println("Affectation supprimée avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression de l'affectation.");
            e.printStackTrace();
        }
    }

    // Lister les classes d'un enseignant
    public List<Classe> listerClassesParEnseignant(int idEnseignant) {
        List<Classe> liste = new ArrayList<>();
        String sql = "SELECT c.* FROM classes c " +
                "JOIN enseignant_classe ec ON c.id_classe = ec.id_classe " +
                "WHERE ec.id_enseignant = ?";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ResultSet rs = ps.executeQuery();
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
            System.out.println("Erreur lors de la récupération des classes.");
            e.printStackTrace();
        }
        return liste;
    }

    // Vérifier si un enseignant est déjà affecté à une classe
    public List<Integer> listerIdClassesParEnseignant(int idEnseignant) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_classe FROM enseignant_classe WHERE id_enseignant = ?";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id_classe"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ids;
    }
}