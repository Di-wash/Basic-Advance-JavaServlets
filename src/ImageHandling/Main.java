package ImageHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException{
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";
        String image_path = "C:\\Users\\mypc\\Desktop\\javaImages\\portfolio_3.png";
        String query = "INSERT INTO image_table(image_data) VALUES (?);";

        try{
            //loading Drivers
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loaded Successfully!!!");

        }catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        try{
            Connection connection = DriverManager.getConnection(url,username, password);
            System.out.println("Connection Established Successfully!!");

            FileInputStream fileInputStream = new FileInputStream(image_path);
            byte[] imageData = new byte[fileInputStream.available()];

            fileInputStream.read(imageData);
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setBytes(1,imageData);

            int affectedRows = preparedStatement.executeUpdate();

            if(affectedRows > 0) {
                System.out.println("Insertion Successfull!!!!" + affectedRows + " no. of rows affected!!!");
            }
            else {
                System.out.println("Insertion Failed!!!!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
