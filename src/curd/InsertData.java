package curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertData {
    public static void main(String[] args) throws SQLException {

                        try {
                    Class.forName("com.mysql.cj.jdbc.Driver");

                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/advjdbc", "root", "root12");

                    String query = "INSERT INTO Student (id, name, marks) VALUES (?, ?, ?)";

                    PreparedStatement pstmt = con.prepareStatement(query);
                    pstmt.setInt(1, 3);     // Id
                    pstmt.setString(2, "Manish");   // Name
                    pstmt.setInt(3, 95);    // Marks

                    int rows = pstmt.executeUpdate();
                    System.out.println(rows + " record inserted.");

                    con.close();
                } catch (Exception e) {
                    System.out.println(e);
                }
            }


}
