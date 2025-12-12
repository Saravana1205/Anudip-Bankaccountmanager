import java.util.Scanner;
import java.util.List;

public class Main {
    private static final String MANAGER_PASSWORD = "admin123"; // change as needed

    public static void main(String[] args) {
        BankAccountManager manager = new BankAccountManager();
        Scanner scanner = new Scanner(System.in);
        CustomerPage customerPage = new CustomerPage(manager, scanner);

        // add some sample accounts (optional)
        manager.createAccount("Alice Kumar", 5000.0);
        manager.createAccount("Ramesh B", 15000.0);

        while (true) {
            System.out.println("\n=== Bank Account Manager ===");
            System.out.println("1. Manager");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");
            String opt = scanner.nextLine().trim();

            if (opt.equals("1")) {
                if (managerLogin(scanner)) {
                    managerMenu(manager, scanner);
                } else {
                    System.out.println("Manager login failed.");
                }
            } else if (opt.equals("2")) {
                customerPage.show();
            } else if (opt.equals("3")) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static boolean managerLogin(Scanner scanner) {
        System.out.print("Enter manager password: ");
        String pass = scanner.nextLine();
        return MANAGER_PASSWORD.equals(pass);
    }

    private static void managerMenu(BankAccountManager manager, Scanner scanner) {
        while (true) {
            System.out.println("\n--- Manager Mode ---");
            System.out.println("1. Add new account");
            System.out.println("2. View all accounts");
            System.out.println("3. View account by number");
            System.out.println("4. Deposit to account");
            System.out.println("5. Withdraw from account");
            System.out.println("6. Modify holder name");
            System.out.println("7. Modify balance directly");
            System.out.println("8. Delete account");
            System.out.println("9. Back to main menu");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter holder name: ");
                    String name = scanner.nextLine();
                    double initBal = readDouble(scanner, "Enter initial balance: ");
                    BankAccount created = manager.createAccount(name, initBal);
                    System.out.println("Account created: " + created);
                    break;
                case "2":
                    List<BankAccount> list = manager.getAllAccounts();
                    if (list.isEmpty()) {
                        System.out.println("No accounts available.");
                    } else {
                        System.out.println("\nAll Accounts:");
                        list.forEach(a -> System.out.println(a));
                    }
                    break;
                case "3":
                    int accNoView = readInt(scanner, "Enter account number: ");
                    BankAccount accView = manager.findAccount(accNoView);
                    if (accView == null) System.out.println("Account not found.");
                    else System.out.println(accView);
                    break;
                case "4":
                    int accNoDep = readInt(scanner, "Enter account number: ");
                    double depAmt = readDouble(scanner, "Enter deposit amount: ");
                    try {
                        boolean okDep = manager.depositToAccount(accNoDep, depAmt);
                        if (okDep) System.out.println("Deposit success. New balance: " + String.format("%.2f", manager.findAccount(accNoDep).getBalance()));
                        else System.out.println("Account not found.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "5":
                    int accNoW = readInt(scanner, "Enter account number: ");
                    double wAmt = readDouble(scanner, "Enter withdraw amount: ");
                    try {
                        Boolean okW = manager.withdrawFromAccount(accNoW, wAmt);
                        if (okW == null || !okW) {
                            if (manager.findAccount(accNoW) == null) System.out.println("Account not found.");
                            else System.out.println("Insufficient funds.");
                        } else {
                            System.out.println("Withdrawal success. New balance: " + String.format("%.2f", manager.findAccount(accNoW).getBalance()));
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "6":
                    int accNoMod = readInt(scanner, "Enter account number: ");
                    System.out.print("Enter new holder name: ");
                    String newName = scanner.nextLine();
                    boolean nmOk = manager.modifyHolderName(accNoMod, newName);
                    System.out.println(nmOk ? "Name updated." : "Account not found.");
                    break;
                case "7":
                    int accNoBal = readInt(scanner, "Enter account number: ");
                    double newBal = readDouble(scanner, "Enter new balance: ");
                    boolean balOk = manager.modifyBalanceDirectly(accNoBal, newBal);
                    System.out.println(balOk ? "Balance updated." : "Account not found.");
                    break;
                case "8":
                    int accNoDel = readInt(scanner, "Enter account number to delete: ");
                    boolean delOk = manager.deleteAccount(accNoDel);
                    System.out.println(delOk ? "Account deleted." : "Account not found.");
                    break;
                case "9":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
