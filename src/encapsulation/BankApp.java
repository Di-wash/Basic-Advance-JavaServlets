package encapsulation;

public class BankApp {
    public static void main(String[] args) {
        // Creating a bank account
        BankAccount account = new BankAccount("9876543210", "Alice Smith", 8000.0);

        // Display initial account details
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder Name: " + account.getAccountHolderName());
        System.out.println("Initial Balance: " + account.getBalance());

        // Perform operations
        account.deposit(3000);
        account.withdraw(2500);
        account.withdraw(15000); // Invalid withdrawal

        // Update account holder name
        account.setAccountHolderName("Alice Johnson");
        System.out.println("Updated Account Holder Name: " + account.getAccountHolderName());
    }
}
