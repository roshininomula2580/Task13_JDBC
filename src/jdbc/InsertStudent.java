package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertStudent {

    public static void main(String[] args) {

        String sql = "INSERT INTO students(name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Rohith");
            ps.setString(2, "rohith@gmail.com");

            ps.executeUpdate();
            System.out.println("✅ Student inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}