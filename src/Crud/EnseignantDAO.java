package Crud;
import Connexion.ConnexionDB;
import Model.Enseignant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EnseignantDAO {

    public List<Enseignant> listerEnseignants() {
        List<Enseignant> liste = new ArrayList<>();
        String sql = "SELECT * FROM enseignants";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Enseignant e = new Enseignant();
                e.setIdEnseignant(rs.getInt("id_enseignant"));
                e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                e.setMatriculeEnseignant(rs.getString("matricule_enseignant"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setEmail(rs.getString("email"));
                e.setTelephone(rs.getString("telephone"));
                e.setSpecialite(rs.getString("specialite"));
                e.setStatut(rs.getString("statut"));

                liste.add(e);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des enseignants.");
            e.printStackTrace();
        }

        return liste;
    }

    public Enseignant chercherEnseignantParId(int id) {
        Enseignant e = null;
        String sql = "SELECT * FROM enseignants WHERE id_enseignant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Enseignant();
                e.setIdEnseignant(rs.getInt("id_enseignant"));
                e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                e.setMatriculeEnseignant(rs.getString("matricule_enseignant"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setEmail(rs.getString("email"));
                e.setTelephone(rs.getString("telephone"));
                e.setSpecialite(rs.getString("specialite"));
                e.setStatut(rs.getString("statut"));
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'enseignant.");
            ex.printStackTrace();
        }

        return e;
    }

    public void ajouterEnseignant(Enseignant e) {
        String sql = "INSERT INTO enseignants (id_utilisateur, matricule_enseignant, nom, prenom, email, telephone, specialite, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getIdUtilisateur());
            ps.setString(2, e.getMatriculeEnseignant());
            ps.setString(3, e.getNom());
            ps.setString(4, e.getPrenom());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getTelephone());
            ps.setString(7, e.getSpecialite());
            ps.setString(8, e.getStatut());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Enseignant ajoute avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de l'enseignant.");
            ex.printStackTrace();
        }
    }

    public void modifierEnseignant(Enseignant e) {
        String sql = "UPDATE enseignants SET id_utilisateur=?, matricule_enseignant=?, nom=?, prenom=?, email=?, telephone=?, specialite=?, statut=? WHERE id_enseignant=?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getIdUtilisateur());
            ps.setString(2, e.getMatriculeEnseignant());
            ps.setString(3, e.getNom());
            ps.setString(4, e.getPrenom());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getTelephone());
            ps.setString(7, e.getSpecialite());
            ps.setString(8, e.getStatut());
            ps.setInt(9, e.getIdEnseignant());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Enseignant modifie avec succes.");
            } else {
                System.out.println("Aucun enseignant trouve avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de l'enseignant.");
            ex.printStackTrace();
        }
    }

    public void supprimerEnseignant(int id) {
        String sql = "DELETE FROM enseignants WHERE id_enseignant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Enseignant supprime avec succes.");
            } else {
                System.out.println("Aucun enseignant trouve avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de l'enseignant.");
            ex.printStackTrace();
        }
    }
    public Enseignant getEnseignantByUtilisateurId(int idUtilisateur) {
        Enseignant e = null;

        String sql = "SELECT * FROM enseignants WHERE id_utilisateur = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUtilisateur);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    e = new Enseignant();

                    e.setIdEnseignant(rs.getInt("id_enseignant"));
                    e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                    e.setMatriculeEnseignant(rs.getString("matricule_enseignant"));
                    e.setNom(rs.getString("nom"));
                    e.setPrenom(rs.getString("prenom"));
                    e.setEmail(rs.getString("email"));
                    e.setTelephone(rs.getString("telephone"));
                    e.setSpecialite(rs.getString("specialite"));
                    e.setStatut(rs.getString("statut"));
                }
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'enseignant par utilisateur.");
            ex.printStackTrace();
        }

        return e;
    }


}
