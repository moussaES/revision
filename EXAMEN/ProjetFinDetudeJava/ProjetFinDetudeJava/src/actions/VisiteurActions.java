package actions;

import modele.Visiteur;
import database.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisiteurActions {
    public static void ajouterVisiteur(Visiteur v) {
        String sql = "INSERT INTO visiteur (nom, prenom, bureau) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getNom());
            stmt.setString(2, v.getPrenom());
            stmt.setString(3, v.getBureau());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Visiteur> getTousLesVisiteurs() {
        List<Visiteur> liste = new ArrayList<>();
        String sql = "SELECT * FROM visiteur";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Visiteur v = new Visiteur(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("bureau")
                );
                liste.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}
