package LabExp;
import java.math.BigDecimal;
import java.util.Scanner;

interface Transaction {
    void deposit(BigDecimal amount);
    void withdraw(BigDecimal amount);
    BigDecimal getBalance();
}

class Account implements Transaction {
    private BigDecimal balance;

    public Account(BigDecimal initialBalance) {
        this.balance = initialBalance;
    }

    private String formatAmount(BigDecimal value) {
        BigDecimal stripped = value.stripTrailingZeros();
        return stripped.scale() <= 0
                ? stripped.toPlainString()
                : value.toPlainString();
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("  Invalid deposit amount");
        } else {
            balance = balance.add(amount);
            System.out.println("  Balance = " + formatAmount(balance));
        }
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("  Invalid withdrawal amount");
        } else if (amount.compareTo(balance) > 0) {
            System.out.println("  Insufficient balance");
        } else {
            balance = balance.subtract(amount);
            System.out.println("  Withdrawal successful, Balance = " + formatAmount(balance));
        }
    }

    @Override
    public BigDecimal getBalance() {
        return balance;
    }
}

public class BankingSystem_exp6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\n  Enter Initial Balance: ");
        Transaction account = new Account(new BigDecimal(sc.next()));

        while (true) {
            System.out.println("\n  1. Deposit  2. Withdraw  3. Check Balance  4. Exit");
            System.out.print("  Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("  Enter Deposit Amount: ");
                    account.deposit(new BigDecimal(sc.next()));
                    break;
                case 2:
                    System.out.print("  Enter Withdrawal Amount: ");
                    account.withdraw(new BigDecimal(sc.next()));
                    break;
                case 3:
                    System.out.println("  Final Balance = " + account.getBalance().toPlainString());
                    break;
                case 4:
                    sc.close();
                    return;
                default:
                    System.out.println("  Invalid choice");
            }
            System.out.println("  +==================================+");
            System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
            System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
            System.out.println("  +==================================+");
        }
    }
}
