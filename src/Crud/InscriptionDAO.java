package Crud;

import Connexion.ConnexionDB;
import Model.Inscription;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InscriptionDAO {

    public List<Inscription> listerInscriptions() {
        List<Inscription> liste = new ArrayList<>();
        String sql = "SELECT * FROM inscriptions";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Inscription i = new Inscription();
                i.setIdInscription(rs.getInt("id_inscription"));
                i.setIdEtudiant(rs.getInt("id_etudiant"));
                i.setIdClasse(rs.getInt("id_classe"));
                i.setAnneeUniversitaire(rs.getString("annee_universitaire"));
                i.setDateInscription(rs.getDate("date_inscription"));
                i.setStatut(rs.getString("statut"));

                liste.add(i);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des inscriptions.");
            e.printStackTrace();
        }

        return liste;
    }

    public Inscription chercherInscriptionParId(int id) {
        Inscription i = null;
        String sql = "SELECT * FROM inscriptions WHERE id_inscription = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                i = new Inscription();
                i.setIdInscription(rs.getInt("id_inscription"));
                i.setIdEtudiant(rs.getInt("id_etudiant"));
                i.setIdClasse(rs.getInt("id_classe"));
                i.setAnneeUniversitaire(rs.getString("annee_universitaire"));
                i.setDateInscription(rs.getDate("date_inscription"));
                i.setStatut(rs.getString("statut"));
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'inscription.");
            ex.printStackTrace();
        }

        return i;
    }

    public void ajouterInscription(Inscription i) {
        String sql = "INSERT INTO inscriptions (id_etudiant, id_classe, annee_universitaire, date_inscription, statut) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, i.getIdEtudiant());
            ps.setInt(2, i.getIdClasse());
            ps.setString(3, i.getAnneeUniversitaire());
            ps.setDate(4, i.getDateInscription());
            ps.setString(5, i.getStatut());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Inscription ajoutee avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de l'inscription.");
            ex.printStackTrace();
        }
    }

    public void modifierInscription(Inscription i) {
        String sql = "UPDATE inscriptions SET id_etudiant=?, id_classe=?, annee_universitaire=?, date_inscription=?, statut=? WHERE id_inscription=?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, i.getIdEtudiant());
            ps.setInt(2, i.getIdClasse());
            ps.setString(3, i.getAnneeUniversitaire());
            ps.setDate(4, i.getDateInscription());
            ps.setString(5, i.getStatut());
            ps.setInt(6, i.getIdInscription());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Inscription modifiee avec succes.");
            } else {
                System.out.println("Aucune inscription trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de l'inscription.");
            ex.printStackTrace();
        }
    }

    public void supprimerInscription(int id) {
        String sql = "DELETE FROM inscriptions WHERE id_inscription = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Inscription supprimee avec succes.");
            } else {
                System.out.println("Aucune inscription trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de l'inscription.");
            ex.printStackTrace();
        }
    }
    public void supprimerInscriptionParEtudiantEtClasse(int idEtudiant, int idClasse) {
        String sql = "DELETE FROM inscriptions WHERE id_etudiant = ? AND id_classe = ?";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEtudiant);
            ps.setInt(2, idClasse);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
