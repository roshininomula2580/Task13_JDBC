package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent {
    public static void main(String[] args) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 1);
            ps.executeUpdate();

            System.out.println("Student deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}