package curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ShowData {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/advjdbc", "root","root12");

            String query ="SELECT * FROM STUDENT ";

           PreparedStatement pstmt = con.prepareStatement(query);
            ResultSet rs =pstmt.executeQuery();
            while (rs.next()){
                System.out.println(rs.getInt(1)+"\t "+ rs.getString(2) + "\t\t" + rs.getInt(3));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
