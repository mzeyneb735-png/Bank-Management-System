package az;

public class SavingsAccount extends az.Account {

    private static final double MIN_BALANCE = 100;

    public SavingsAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Çıxarılan məbləğ mənfi və ya sıfır ola bilməz");
        }
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientFundsException(
                    "SavingsAccount-da minimum " + MIN_BALANCE + " AZN qalmalıdır. Kifayət qədər vəsait yoxdur.");
        }
        balance -= amount;
    }

    @Override
    public void printInfo() {
        System.out.println("[Savings] Hesab nömrəsi: " + getAccountNumber() +
                ", Sahibi: " + getOwnerName() +
                ", Balans: " + balance + " AZN");
    }
}