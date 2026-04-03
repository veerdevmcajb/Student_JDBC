package curd;

import java.sql.*;

public class UpdateData {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/advjdbc", "root", "root12");

            String query = "UPDATE Student SET marks = ? WHERE id = ?";

            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, 80);  // new marks
            pstmt.setInt(2, 1);   // student id

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record updated.");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

