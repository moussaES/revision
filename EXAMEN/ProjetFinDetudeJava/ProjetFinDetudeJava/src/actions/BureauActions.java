package actions;

import modele.Bureau;
import database.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BureauActions {
    public static void ajouterBureau(Bureau bureau) {
        String sql = "INSERT INTO bureau (nom) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bureau.getNom());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Bureau> getTousLesBureaux() {
        List<Bureau> liste = new ArrayList<>();
        String sql = "SELECT * FROM bureau";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Bureau b = new Bureau(rs.getInt("id"), rs.getString("nom"));
                liste.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}
