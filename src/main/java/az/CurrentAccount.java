package az;

public class CurrentAccount extends az.Account {

    private static final double MAX_OVERDRAFT = 500;

    public CurrentAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Çıxarılan məbləğ mənfi və ya sıfır ola bilməz");
        }
        if (balance - amount < -MAX_OVERDRAFT) {
            throw new InsufficientFundsException(
                    "CurrentAccount-da maksimum " + MAX_OVERDRAFT + " AZN overdraft istifadə oluna bilər.");
        }
        balance -= amount;
    }

    @Override
    public void printInfo() {
        System.out.println("[Current] Hesab nömrəsi: " + getAccountNumber() +
                ", Sahibi: " + getOwnerName() +
                ", Balans: " + balance + " AZN");
    }
}