package Crud;

import Connexion.ConnexionDB;
import Model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UtilisateurDAO {

    public Utilisateur seConnecter(String username, String password) {
        Utilisateur utilisateur = null;

        String sql = "SELECT * FROM utilisateurs WHERE username = ? AND password = ?";

        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                utilisateur = new Utilisateur();
                utilisateur.setIdUtilisateur(rs.getInt("id_utilisateur"));
                utilisateur.setUsername(rs.getString("username"));
                utilisateur.setPassword(rs.getString("password"));
                utilisateur.setRole(rs.getString("role"));
                utilisateur.setStatut(rs.getString("statut"));
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de l'authentification.");
            e.printStackTrace();
        }

        return utilisateur;
    }
}