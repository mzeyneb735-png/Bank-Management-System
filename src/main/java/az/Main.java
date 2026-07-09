package az;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<az.Account> accounts = new ArrayList<>();

        az.Account savings1 = new SavingsAccount("SA001", "Aygün Məmmədova", 500);
        az.Account current1 = new CurrentAccount("CA001", "Rəşad Əliyev", 300);
        az.Account savings2 = new SavingsAccount("SA002", "Nərmin Hüseynova", 1000);

        accounts.add(savings1);
        accounts.add(current1);
        accounts.add(savings2);

        savings1.deposit(200);
        current1.withdraw(600);
        try {
            savings1.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println("XƏTA: " + e.getMessage());
        }

        try {
            current1.deposit(-50);
        } catch (InvalidAmountException e) {
            System.out.println("XƏTA: " + e.getMessage());
        }

        try {
            current1.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println("XƏTA: " + e.getMessage());
        }

        System.out.println("\n--- Bütün hesabların məlumatları (Polymorphism) ---");
        for (az.Account acc : accounts) {
            acc.printInfo();
        }
    }
}