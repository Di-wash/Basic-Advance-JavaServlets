package JDBCPractice;

import java.sql.*;

import static java.lang.Class.forName;

public class FetchingData {
    public static void main(String[] args) throws ClassNotFoundException{
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";
        String query = "Select * from employees;";

        //loading drivers
        try{
            Class.forName("com.mysql.jdbc.Drivers");
            System.out.println("Drivers Connected Successfully!!!");

        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        //checking the connection with database
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully!!!");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String job_title = rs.getString("job_title");
                double salary = rs.getDouble("salary");

                System.out.println();
                System.out.println("************************");
                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Job_Title: " + job_title);
                System.out.println("Salary: " + salary);
            }

            //closing connections/
            rs.close();
            stmt.close();
            con.close();

            System.out.println();
            System.out.println("Connection Closed Successfully!!!!");
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
