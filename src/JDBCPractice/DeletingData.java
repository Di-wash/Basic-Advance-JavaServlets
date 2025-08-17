package JDBCPractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeletingData {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";

        // for delete process
        String query = "DELETE FROM employees WHERE id = 3;";

        try {
            // Loading the JDBC driver to the project
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Drivers loaded Successfully!!!");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            // Establishing the connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established Successfully!!!!");

            // Creating a statement object
            Statement stmt = con.createStatement();

            // Executing the delete query
            int rowAffected = stmt.executeUpdate(query);

            // Checking if the deletion was successful
            if (rowAffected > 0) {
                System.out.println("Delete Successful!! " + rowAffected + " Row(s) Deleted");
            } else {
                System.out.println("Delete Failed! No rows found with the given condition.");
            }

            // Closing resources
            stmt.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
