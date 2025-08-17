package inheritance;

public class BankAccount {
    public String accountNumber;
    public String accountHolderName;
    public double balance;

    public BankAccount(String accountNumber, String accountHolderName, double balance){
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0) {
            balance += amount;
            System.out.println("The amount of " + amount + " is credited/depositted to your account successfully!!");
        }
        else{
            System.out.println("Invalid amount entered!");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("The amount of " + amount + " is debitted/withdrawed from your account successfully!!");
        }
        else{
            System.out.println("Invalid amount entered!");
        }
    }

    public void displayInfo(){
        System.out.println("Your Account information: ");
        System.out.println("AccountNumber: " + accountNumber + " AccountHolderName: " + accountHolderName + " Balance: " + balance);
    }

        public static void main(String[] args) {
            SavingsAccount savings = new SavingsAccount("SA123", "Alice", 1000, 5);
            CheckingAccount checking = new CheckingAccount("CA456", "Bob", 500, 200);

            System.out.println("Savings Account Info:");
            savings.displayInfo();
            savings.deposit(500);
            savings.applyInterest();
            savings.withdraw(300);

            System.out.println("\nChecking Account Info:");
            checking.displayInfo();
            checking.deposit(200);
            checking.setOverdraftLimit(300);
            checking.withdraw(600);
        }
    }

