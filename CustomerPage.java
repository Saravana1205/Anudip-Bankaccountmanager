import java.util.Scanner;

public class CustomerPage {
    private BankAccountManager manager;
    private Scanner scanner;

    public CustomerPage(BankAccountManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void show() {
        while (true) {
            System.out.println("\n--- Customer Page ---");
            System.out.print("Enter your account number (or 0 to go back): ");
            int accNo = readInt();
            if (accNo == 0) return;

            BankAccount acc = manager.findAccount(accNo);
            if (acc == null) {
                System.out.println("Account not found. Try again.");
                continue;
            }

            customerMenu(acc);
        }
    }

    private void customerMenu(BankAccount acc) {
        while (true) {
            System.out.println("\nCustomer - Account: " + acc.getAccountNumber() + " | Holder: " + acc.getHolderName());
            System.out.println("1. View account details");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Back to previous menu");
            System.out.print("Choose: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    System.out.println(acc);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dAmt = readDouble();
                    try {
                        manager.depositToAccount(acc.getAccountNumber(), dAmt);
                        System.out.println("Deposit successful. New balance: " + String.format("%.2f", acc.getBalance()));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double wAmt = readDouble();
                    try {
                        boolean ok = manager.withdrawFromAccount(acc.getAccountNumber(), wAmt);
                        if (ok) System.out.println("Withdrawal successful. New balance: " + String.format("%.2f", acc.getBalance()));
                        else System.out.println("Insufficient funds.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid integer: ");
            scanner.next();
        }
        int v = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return v;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double v = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return v;
    }
}
