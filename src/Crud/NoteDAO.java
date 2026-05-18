package Crud;

import Connexion.ConnexionDB;
import Model.Note;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



public class NoteDAO {
    public List<Note> listerNotes() {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT * FROM notes";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Note n = new Note();
                n.setIdNote(rs.getInt("id_note"));
                n.setIdEtudiant(rs.getInt("id_etudiant"));
                n.setIdMatiere(rs.getInt("id_matiere"));
                n.setTypeNote(rs.getString("type_note"));
                n.setValeur(rs.getDouble("valeur"));
                n.setSemestre(rs.getInt("semestre"));
                n.setDateNote(rs.getDate("date_note"));
                n.setCommentaire(rs.getString("commentaire"));

                liste.add(n);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des notes.");
            e.printStackTrace();
        }

        return liste;
    }

    public Note chercherNoteParId(int id) {
        Note n = null;
        String sql = "SELECT * FROM notes WHERE id_note = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                n = new Note();
                n.setIdNote(rs.getInt("id_note"));
                n.setIdEtudiant(rs.getInt("id_etudiant"));
                n.setIdMatiere(rs.getInt("id_matiere"));
                n.setTypeNote(rs.getString("type_note"));
                n.setValeur(rs.getDouble("valeur"));
                n.setSemestre(rs.getInt("semestre"));
                n.setDateNote(rs.getDate("date_note"));
                n.setCommentaire(rs.getString("commentaire"));
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de la note.");
            ex.printStackTrace();
        }

        return n;
    }

    public void ajouterNote(Note n) {
        String sql = "INSERT INTO notes (id_etudiant, id_matiere, type_note, valeur, semestre, date_note, commentaire) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, n.getIdEtudiant());
            ps.setInt(2, n.getIdMatiere());
            ps.setString(3, n.getTypeNote());
            ps.setDouble(4, n.getValeur());
            ps.setInt(5, n.getSemestre());
            ps.setDate(6, n.getDateNote());
            ps.setString(7, n.getCommentaire());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Note ajoutee avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de la note.");
            ex.printStackTrace();
        }
    }

    public void modifierNote(Note n) {
        String sql = "UPDATE notes SET id_etudiant=?, id_matiere=?, type_note=?, valeur=?, semestre=?, date_note=?, commentaire=? WHERE id_note=?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, n.getIdEtudiant());
            ps.setInt(2, n.getIdMatiere());
            ps.setString(3, n.getTypeNote());
            ps.setDouble(4, n.getValeur());
            ps.setInt(5, n.getSemestre());
            ps.setDate(6, n.getDateNote());
            ps.setString(7, n.getCommentaire());
            ps.setInt(8, n.getIdNote());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Note modifiee avec succes.");
            } else {
                System.out.println("Aucune note trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de la note.");
            ex.printStackTrace();
        }
    }

    public void supprimerNote(int id) {
        String sql = "DELETE FROM notes WHERE id_note = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Note supprimee avec succes.");
            } else {
                System.out.println("Aucune note trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de la note.");
            ex.printStackTrace();
        }
    }
    public List<Note> listerNotesParEtudiant(int idEtudiant) {
        List<Note> liste = new ArrayList<>();

        String sql = "SELECT * FROM notes WHERE id_etudiant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Note n = new Note();

                    n.setIdNote(rs.getInt("id_note"));
                    n.setIdEtudiant(rs.getInt("id_etudiant"));
                    n.setIdMatiere(rs.getInt("id_matiere"));
                    n.setTypeNote(rs.getString("type_note"));
                    n.setValeur(rs.getDouble("valeur"));
                    n.setSemestre(rs.getInt("semestre"));
                    n.setDateNote(rs.getDate("date_note"));
                    n.setCommentaire(rs.getString("commentaire"));

                    liste.add(n);
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des notes de l'etudiant.");
            e.printStackTrace();
        }

        return liste;
    }
    public double calculerMoyenneEtudiant(int idEtudiant) {
        String sql = "SELECT AVG(valeur) AS moyenne FROM notes WHERE id_etudiant = ?";
        double moyenne = 0;

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    moyenne = rs.getDouble("moyenne");
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lors du calcul de la moyenne de l'etudiant.");
            e.printStackTrace();
        }

        return moyenne;
    }
    public String resultatEtudiant(int idEtudiant) {
        double moyenne = calculerMoyenneEtudiant(idEtudiant);

        if (moyenne >= 10) {
            return "ADMIS";
        } else {
            return "NON ADMIS";
        }
    }


}
