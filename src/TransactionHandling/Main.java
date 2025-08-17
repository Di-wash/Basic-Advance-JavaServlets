package TransactionHandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "123diwash!@#";
        String withdrawQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?;";
        String depositQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?;";

        try{
            Class.forName("com.mysql.jdbc.cj.Driver");
            System.out.println("Drivers loaded successfully!!!!");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection established successfully!!!!!");

            connection.setAutoCommit(false);

            try{
                PreparedStatement depositStatement = connection.prepareStatement(depositQuery);
                PreparedStatement withdrawStatement = connection.prepareStatement(withdrawQuery);

                withdrawStatement.setDouble(1,500.00);
                withdrawStatement.setString(2,"account321");
                depositStatement.setDouble(1,500.00);
                depositStatement.setString(2,"account123");

                int rowsAffectedWithdrawl = withdrawStatement.executeUpdate();
                int rowsAffectedDeposit = depositStatement.executeUpdate();

                if(rowsAffectedDeposit > 0 && rowsAffectedWithdrawl>0){
                    connection.commit();
                    System.out.println("Transaction Successful!!!!!!");
                }
                else {
                    connection.rollback();
                    System.out.println("Transaction failed!");
                }
            }catch (SQLException e){
                System.out.println(e.getMessage());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
