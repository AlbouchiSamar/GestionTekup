package Crud;

import Connexion.ConnexionDB;
import Model.Absence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class AbsenceDAO {

    public List<Absence> listerAbsences() {
        List<Absence> liste = new ArrayList<>();
        String sql = "SELECT * FROM absences";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Absence a = new Absence();
                a.setIdAbsence(rs.getInt("id_absence"));
                a.setIdEtudiant(rs.getInt("id_etudiant"));
                a.setIdMatiere(rs.getInt("id_matiere"));
                a.setDateAbsence(rs.getDate("date_absence"));
                a.setNombreHeures(rs.getInt("nombre_heures"));
                a.setJustification(rs.getString("justification"));
                a.setMotif(rs.getString("motif"));

                liste.add(a);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des absences.");
            e.printStackTrace();
        }

        return liste;
    }

    public Absence chercherAbsenceParId(int id) {
        Absence a = null;
        String sql = "SELECT * FROM absences WHERE id_absence = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                a = new Absence();
                a.setIdAbsence(rs.getInt("id_absence"));
                a.setIdEtudiant(rs.getInt("id_etudiant"));
                a.setIdMatiere(rs.getInt("id_matiere"));
                a.setDateAbsence(rs.getDate("date_absence"));
                a.setNombreHeures(rs.getInt("nombre_heures"));
                a.setJustification(rs.getString("justification"));
                a.setMotif(rs.getString("motif"));
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de l'absence.");
            ex.printStackTrace();
        }

        return a;
    }

    public void ajouterAbsence(Absence a) {
        String sql = "INSERT INTO absences (id_etudiant, id_matiere, date_absence, nombre_heures, justification, motif) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getIdEtudiant());
            ps.setInt(2, a.getIdMatiere());
            ps.setDate(3, a.getDateAbsence());
            ps.setInt(4, a.getNombreHeures());
            ps.setString(5, a.getJustification());
            ps.setString(6, a.getMotif());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Absence ajoutee avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de l'absence.");
            ex.printStackTrace();
        }
    }

    public void modifierAbsence(Absence a) {
        String sql = "UPDATE absences SET id_etudiant=?, id_matiere=?, date_absence=?, nombre_heures=?, justification=?, motif=? WHERE id_absence=?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getIdEtudiant());
            ps.setInt(2, a.getIdMatiere());
            ps.setDate(3, a.getDateAbsence());
            ps.setInt(4, a.getNombreHeures());
            ps.setString(5, a.getJustification());
            ps.setString(6, a.getMotif());
            ps.setInt(7, a.getIdAbsence());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Absence modifiee avec succes.");
            } else {
                System.out.println("Aucune absence trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de l'absence.");
            ex.printStackTrace();
        }
    }

    public void supprimerAbsence(int id) {
        String sql = "DELETE FROM absences WHERE id_absence = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Absence supprimee avec succes.");
            } else {
                System.out.println("Aucune absence trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de l'absence.");
            ex.printStackTrace();
        }
    }
    public List<Absence> listerAbsencesParEtudiant(int idEtudiant) {
        List<Absence> liste = new ArrayList<>();

        String sql = "SELECT * FROM absences WHERE id_etudiant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Absence a = new Absence();

                    a.setIdAbsence(rs.getInt("id_absence"));
                    a.setIdEtudiant(rs.getInt("id_etudiant"));
                    a.setIdMatiere(rs.getInt("id_matiere"));
                    a.setDateAbsence(rs.getDate("date_absence"));
                    a.setNombreHeures(rs.getInt("nombre_heures"));
                    a.setJustification(rs.getString("justification"));
                    a.setMotif(rs.getString("motif"));

                    liste.add(a);
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des absences de l'etudiant.");
            e.printStackTrace();
        }

        return liste;
    }
    public int calculerTotalAbsencesEtudiant(int idEtudiant) {
        String sql = "SELECT SUM(nombre_heures) AS total_absences FROM absences WHERE id_etudiant = ?";
        int total = 0;

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt("total_absences");
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors du calcul des absences de l'etudiant.");
            e.printStackTrace();
        }

        return total;
    }
    public int calculerTotalAbsencesParEnseignant(int idEnseignant) {
        String sql = "SELECT SUM(a.nombre_heures) AS total_absences " +
                "FROM absences a " +
                "JOIN matieres m ON a.id_matiere = m.id_matiere " +
                "WHERE m.id_enseignant = ?";

        int total = 0;

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEnseignant);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt("total_absences");
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors du calcul des absences de l'enseignant.");
            e.printStackTrace();
        }

        return total;
    }
}
