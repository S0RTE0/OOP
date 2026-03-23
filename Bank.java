import java.util.HashMap;

public class Bank {
    private HashMap<Long, BankAccount> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    public void createAccount(String name, int age, double bal) {
        BankAccount acc = new BankAccount(name, age, bal);
        accounts.put(acc.getCard(), acc);
    }

    public BankAccount getAccount(long card) {
        return accounts.get(card);
    }

    public void printAccount() {
        for (BankAccount value : accounts.values()) {
            value.printAccount();
        }
    }

    public void transferMoney(long fromCard, long toCard, double amount) {
        BankAccount acc1 = getAccount(fromCard);
        BankAccount acc2 = getAccount(toCard);
        if (acc1.getBalance() >= amount && amount > 0) {
            acc1.withdrawBalance(amount);
            acc2.addBalance(amount);
        } else {
            System.out.println("Error.");
        }
    }

}