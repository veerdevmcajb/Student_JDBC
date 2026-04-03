package curd;

import java.sql.*;

public class DeleteData {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/advjdbc", "root", "root12");

            String query = "DELETE FROM Student WHERE id = ?";

            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, 2); // student id

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record deleted.");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

