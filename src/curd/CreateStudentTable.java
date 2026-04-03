package curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateStudentTable {

    public static void main(String[] args) {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create  Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/advjdbc", "root", "root12");

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Create Table
            String createTable = "CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "marks INT)";
            stmt.executeUpdate(createTable);
            System.out.println("Student table created successfully.");

            // Step 5: Insert Record
            String insertData = "INSERT INTO Student VALUES (1, 'Ram', 65)";
            stmt.executeUpdate(insertData);
            System.out.println("Record inserted successfully.");

            // Step 6: Close Connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
