package Chapter_11;
import Chapter_9.Account;
public class Exer11_3 {
    public static void main(String[] args) {
        Account account = new Account(1, 500);
        SavingsAccount savingsAccount = new SavingsAccount(2, 1000);
        CheckingAccount checkingAccount = new CheckingAccount(500, 3, 200);

        System.out.println(account);
        System.out.println(savingsAccount);
        System.out.println(checkingAccount);

        // Test withdraw methods
        account.withdraw(100);
        savingsAccount.withdraw(150);
        checkingAccount.withdraw(600);

        System.out.println("\nAfter Withdrawals:");
        System.out.println(account);
        System.out.println(savingsAccount);
        System.out.println(checkingAccount);
    }
}
class SavingsAccount extends Account{
    public SavingsAccount(int newId, double newBalance){
        super(newId, newBalance);
    }
    @Override
    public void withdraw(double amount){
        if (amount < getBalance()){
            setBalance(getBalance() - amount);
        }
        else
            System.out.println("Insufficient balance");
    }
    @Override
    public String toString() {
        return "CheckingAccount [accountNumber=" + getId() + ", balance=" + getBalance() + ", overdraftLimit=" + 0 + "]";
    }
}

class CheckingAccount extends Account{
    private final int overDraftLimit;
    public CheckingAccount(int ove, int newId, double newBalance){
        super(newId, newBalance);
        overDraftLimit = ove;
    }
    @Override
    public void withdraw(double amount){
        if (amount < getBalance() + overDraftLimit){
            setBalance(getBalance() - amount);
        }
        else
            System.out.println("Insufficient balance");
    }
    @Override
    public String toString() {
        return "SavingsAccount [accountNumber=" + getId() + ", balance=" + getBalance() + "]";
    }
}
