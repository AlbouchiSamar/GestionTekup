package Crud;

import Connexion.ConnexionDB;
import Model.Etudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    public List<Etudiant> listerEtudiants() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM etudiants";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Etudiant e = new Etudiant();

                e.setIdEtudiant(rs.getInt("id_etudiant"));
                e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                e.setMatricule(rs.getString("matricule"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setSexe(rs.getString("sexe"));
                e.setDateNaissance(rs.getDate("date_naissance"));
                e.setEmail(rs.getString("email"));
                e.setTelephone(rs.getString("telephone"));
                e.setAdresse(rs.getString("adresse"));
                e.setStatut(rs.getString("statut"));

                liste.add(e);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des etudiants.");
            e.printStackTrace();
        }

        return liste;
    }

    public Etudiant chercherEtudiantParId(int id) {
        Etudiant e = null;
        String sql = "SELECT * FROM etudiants WHERE id_etudiant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    e = new Etudiant();

                    e.setIdEtudiant(rs.getInt("id_etudiant"));
                    e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                    e.setMatricule(rs.getString("matricule"));
                    e.setNom(rs.getString("nom"));
                    e.setPrenom(rs.getString("prenom"));
                    e.setSexe(rs.getString("sexe"));
                    e.setDateNaissance(rs.getDate("date_naissance"));
                    e.setEmail(rs.getString("email"));
                    e.setTelephone(rs.getString("telephone"));
                    e.setAdresse(rs.getString("adresse"));
                    e.setStatut(rs.getString("statut"));
                }
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'etudiant.");
            ex.printStackTrace();
        }

        return e;
    }

    public Etudiant getEtudiantByUtilisateurId(int idUtilisateur) {
        Etudiant e = null;
        String sql = "SELECT * FROM etudiants WHERE id_utilisateur = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUtilisateur);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    e = new Etudiant();

                    e.setIdEtudiant(rs.getInt("id_etudiant"));
                    e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                    e.setMatricule(rs.getString("matricule"));
                    e.setNom(rs.getString("nom"));
                    e.setPrenom(rs.getString("prenom"));
                    e.setSexe(rs.getString("sexe"));
                    e.setDateNaissance(rs.getDate("date_naissance"));
                    e.setEmail(rs.getString("email"));
                    e.setTelephone(rs.getString("telephone"));
                    e.setAdresse(rs.getString("adresse"));
                    e.setStatut(rs.getString("statut"));
                }
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'etudiant par utilisateur.");
            ex.printStackTrace();
        }

        return e;
    }

    public void ajouterEtudiant(Etudiant e) {
        String sql = "INSERT INTO etudiants (id_utilisateur, matricule, nom, prenom, sexe, date_naissance, email, telephone, adresse, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getIdUtilisateur());
            ps.setString(2, e.getMatricule());
            ps.setString(3, e.getNom());
            ps.setString(4, e.getPrenom());
            ps.setString(5, e.getSexe());
            ps.setDate(6, e.getDateNaissance());
            ps.setString(7, e.getEmail());
            ps.setString(8, e.getTelephone());
            ps.setString(9, e.getAdresse());
            ps.setString(10, e.getStatut());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Etudiant ajoute avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de l'etudiant.");
            ex.printStackTrace();
        }
    }

    public void modifierEtudiant(Etudiant e) {
        String sql = "UPDATE etudiants SET id_utilisateur = ?, matricule = ?, nom = ?, prenom = ?, sexe = ?, date_naissance = ?, email = ?, telephone = ?, adresse = ?, statut = ? WHERE id_etudiant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getIdUtilisateur());
            ps.setString(2, e.getMatricule());
            ps.setString(3, e.getNom());
            ps.setString(4, e.getPrenom());
            ps.setString(5, e.getSexe());
            ps.setDate(6, e.getDateNaissance());
            ps.setString(7, e.getEmail());
            ps.setString(8, e.getTelephone());
            ps.setString(9, e.getAdresse());
            ps.setString(10, e.getStatut());
            ps.setInt(11, e.getIdEtudiant());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Etudiant modifie avec succes.");
            } else {
                System.out.println("Aucun etudiant trouve avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de l'etudiant.");
            ex.printStackTrace();
        }
    }

    public void supprimerEtudiant(int id) {
        String sql = "DELETE FROM etudiants WHERE id_etudiant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Etudiant supprime avec succes.");
            } else {
                System.out.println("Aucun etudiant trouve avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de l'etudiant.");
            ex.printStackTrace();
        }
    }
    public List<Etudiant> listerEtudiantsParEnseignant(int idEnseignant) {
        List<Etudiant> liste = new ArrayList<>();

        String sql = "SELECT DISTINCT e.* " +
                "FROM etudiants e " +
                "JOIN notes n ON e.id_etudiant = n.id_etudiant " +
                "JOIN matieres m ON n.id_matiere = m.id_matiere " +
                "WHERE m.id_enseignant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEnseignant);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Etudiant e = new Etudiant();

                    e.setIdEtudiant(rs.getInt("id_etudiant"));
                    e.setIdUtilisateur(rs.getInt("id_utilisateur"));
                    e.setMatricule(rs.getString("matricule"));
                    e.setNom(rs.getString("nom"));
                    e.setPrenom(rs.getString("prenom"));
                    e.setSexe(rs.getString("sexe"));
                    e.setDateNaissance(rs.getDate("date_naissance"));
                    e.setEmail(rs.getString("email"));
                    e.setTelephone(rs.getString("telephone"));
                    e.setAdresse(rs.getString("adresse"));
                    e.setStatut(rs.getString("statut"));

                    liste.add(e);
                }
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'affichage des etudiants lies a l'enseignant.");
            ex.printStackTrace();
        }

        return liste;
    }
    // Retourne les étudiants déjà inscrits dans une classe
    public List<Etudiant> listerEtudiantsParClasse(int idClasse) {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT e.* FROM etudiants e " +
                "JOIN inscriptions i ON e.id_etudiant = i.id_etudiant " +
                "WHERE i.id_classe = ?";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idClasse);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Etudiant e = new Etudiant();
                e.setIdEtudiant(rs.getInt("id_etudiant"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setMatricule(rs.getString("matricule"));
                e.setEmail(rs.getString("email"));
                liste.add(e);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }
}