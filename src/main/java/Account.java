package az;

public abstract class Account {

    private String accountNumber;
    private String ownerName;
    protected double balance;

    public Account(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Yatırılan məbləğ mənfi və ya sıfır ola bilməz");
        }
        balance += amount;
    }

    public abstract void withdraw(double amount);

    public void printInfo() {
        System.out.println("Hesab nömrəsi: " + accountNumber +
                ", Sahibi: " + ownerName +
                ", Balans: " + balance + " AZN");
    }
}