package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {
    public static void main(String[] args) {

        String sql = "UPDATE students SET email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "rohith_updated@gmail.com");
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Student updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}