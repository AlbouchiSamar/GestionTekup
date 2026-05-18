package Crud;

import Connexion.ConnexionDB;
import Model.Matiere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {
    public List<Matiere> listerMatieres() {
        List<Matiere> liste = new ArrayList<>();
        String sql = "SELECT * FROM matieres";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Matiere m = new Matiere();
                m.setIdMatiere(rs.getInt("id_matiere"));
                m.setCodeMatiere(rs.getString("code_matiere"));
                m.setNomMatiere(rs.getString("nom_matiere"));
                m.setCoefficient(rs.getDouble("coefficient"));
                m.setSemestre(rs.getInt("semestre"));
                m.setVolumeHoraire(rs.getInt("volume_horaire"));
                m.setIdEnseignant(rs.getInt("id_enseignant"));

                liste.add(m);
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des matieres.");
            e.printStackTrace();
        }

        return liste;
    }

    public Matiere chercherMatiereParId(int id) {
        Matiere m = null;
        String sql = "SELECT * FROM matieres WHERE id_matiere = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                m = new Matiere();
                m.setIdMatiere(rs.getInt("id_matiere"));
                m.setCodeMatiere(rs.getString("code_matiere"));
                m.setNomMatiere(rs.getString("nom_matiere"));
                m.setCoefficient(rs.getDouble("coefficient"));
                m.setSemestre(rs.getInt("semestre"));
                m.setVolumeHoraire(rs.getInt("volume_horaire"));
                m.setIdEnseignant(rs.getInt("id_enseignant"));
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la recherche de la matiere.");
            ex.printStackTrace();
        }

        return m;
    }

    public void ajouterMatiere(Matiere m) {
        String sql = "INSERT INTO matieres (code_matiere, nom_matiere, coefficient, semestre, volume_horaire, id_enseignant) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCodeMatiere());
            ps.setString(2, m.getNomMatiere());
            ps.setDouble(3, m.getCoefficient());
            ps.setInt(4, m.getSemestre());
            ps.setInt(5, m.getVolumeHoraire());
            ps.setInt(6, m.getIdEnseignant());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Matiere ajoutee avec succes.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'ajout de la matiere.");
            ex.printStackTrace();
        }
    }

    public void modifierMatiere(Matiere m) {
        String sql = "UPDATE matieres SET code_matiere=?, nom_matiere=?, coefficient=?, semestre=?, volume_horaire=?, id_enseignant=? WHERE id_matiere=?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCodeMatiere());
            ps.setString(2, m.getNomMatiere());
            ps.setDouble(3, m.getCoefficient());
            ps.setInt(4, m.getSemestre());
            ps.setInt(5, m.getVolumeHoraire());
            ps.setInt(6, m.getIdEnseignant());
            ps.setInt(7, m.getIdMatiere());

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Matiere modifiee avec succes.");
            } else {
                System.out.println("Aucune matiere trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la modification de la matiere.");
            ex.printStackTrace();
        }
    }

    public void supprimerMatiere(int id) {
        String sql = "DELETE FROM matieres WHERE id_matiere = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Matiere supprimee avec succes.");
            } else {
                System.out.println("Aucune matiere trouvee avec cet id.");
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de la suppression de la matiere.");
            ex.printStackTrace();
        }
    }
    public List<Matiere> listerMatieresParEnseignant(int idEnseignant) {
        List<Matiere> liste = new ArrayList<>();

        String sql = "SELECT * FROM matieres WHERE id_enseignant = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEnseignant);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Matiere m = new Matiere();

                    m.setIdMatiere(rs.getInt("id_matiere"));
                    m.setCodeMatiere(rs.getString("code_matiere"));
                    m.setNomMatiere(rs.getString("nom_matiere"));
                    m.setCoefficient(rs.getDouble("coefficient"));
                    m.setSemestre(rs.getInt("semestre"));
                    m.setVolumeHoraire(rs.getInt("volume_horaire"));
                    m.setIdEnseignant(rs.getInt("id_enseignant"));

                    liste.add(m);
                }
            }

        } catch (Exception ex) {
            System.out.println("Erreur lors de l'affichage des matieres de l'enseignant.");
            ex.printStackTrace();
        }

        return liste;
    }
}
