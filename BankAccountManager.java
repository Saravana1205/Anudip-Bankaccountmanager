import java.util.*;

public class BankAccountManager {
    private Map<Integer, BankAccount> accounts;
    private int nextAccountNumber;

    public BankAccountManager() {
        accounts = new HashMap<>();
        nextAccountNumber = 1001; // starting account number
    }

    public synchronized BankAccount createAccount(String holderName, double initialBalance) {
        int accNo = nextAccountNumber++;
        BankAccount acc = new BankAccount(accNo, holderName, initialBalance);
        accounts.put(accNo, acc);
        return acc;
    }

    public List<BankAccount> getAllAccounts() {
        List<BankAccount> list = new ArrayList<>(accounts.values());
        list.sort(Comparator.comparingInt(BankAccount::getAccountNumber));
        return list;
    }

    public BankAccount findAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean deleteAccount(int accountNumber) {
        return accounts.remove(accountNumber) != null;
    }

    public boolean depositToAccount(int accountNumber, double amount) {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null) return false;
        acc.deposit(amount);
        return true;
    }

    public boolean withdrawFromAccount(int accountNumber, double amount) {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null) return false;
        return acc.withdraw(amount);
    }

    public boolean modifyHolderName(int accountNumber, String newName) {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null) return false;
        acc.setHolderName(newName);
        return true;
    }

    public boolean modifyBalanceDirectly(int accountNumber, double newBalance) {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null) return false;
        acc.setBalance(newBalance);
        return true;
    }
}
