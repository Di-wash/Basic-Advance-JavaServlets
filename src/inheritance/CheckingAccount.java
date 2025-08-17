package inheritance;
class CheckingAccount extends BankAccount {
    double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public void setOverdraftLimit(double limit) {
        overdraftLimit = limit;
        System.out.println("Overdraft limit set to: " + overdraftLimit);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}
