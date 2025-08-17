package PreparedStatement;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException{
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";
        String query = "Select * from employees WHERE name = ? AND job_title = ? ;";

        try {
            //loading Drivers
            Class.forName("com.mysql.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            //Creating Connection
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully!!");

//            Statement statement = DriverManager.getConnection();

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,"dipsan");
            preparedStatement.setString(2,"tutor");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String job_title = resultSet.getString("job_title");
                double salary = resultSet.getDouble("salary");


                System.out.println();
                System.out.println("Id : " + id);
                System.out.println("Name : " + name);
                System.out.println("Job Title : " + job_title);
                System.out.println("Salary : " + salary);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();
            System.out.println("Connection Closed Successfully!!!");
//            System.out.println("You're a good programmer.");


        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
