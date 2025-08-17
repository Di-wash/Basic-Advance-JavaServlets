package JDBCPractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertingData {
    public static void main(String[] args) throws ClassNotFoundException{
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";

        //for insertion process
//        String query = "INSERT INTO employees (id, name, job_title, salary) VALUES (3, 'Hari', 'UI Designer', 56000.00);";
        String query = "INSERT INTO employees (id, name, job_title, salary) VALUES (3, 'Hari', 'UI Designer', 56000.00);";

        try{
            //loading the jdbc driver to the project
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loaded Successfully!!!");

        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection established Successfully!!!!");

            Statement stmt = con.createStatement();

            int rowAffected = stmt.executeUpdate(query);

            if(rowAffected > 0){
                System.out.println( "Insertion Successfyll!!" + rowAffected + " Rows Affected");
            }else{
                System.out.println("Insertion Failed!");
            }

            stmt.close();
            con.close();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
