package Chapter_9;
import java.util.Date;

class Exer9_7 {
    public static void main(String[] args) {
        Account object1 = new Account(1122, 20000);
        object1.setAnnualInterestRate(4.5);
        object1.withdraw(2500);
        object1.deposit(3000);
        System.out.println(object1.getBalance());
        System.out.println(object1);
        System.out.println(object1);
    }
}
public class Account{
    private int id = 0;
    private double balance = 0;
    private double annualInterestRate = 0;
    private Date dateCreated = new Date();
    Account(){
    }
    public Account(int newId, double newBalance){
        this.id = newId;
        this.balance = newBalance;
    }
    public int getId(){
        return id;
    }
    public double getBalance(){
        return balance;
    }
    public double getAnnualInterestRate(){
        return annualInterestRate;
    }
    public void setId(int newId){
        this.id = newId;
    }
    public void setBalance(double newBalance){
        this.balance = newBalance;
    }
    public void setAnnualInterestRate(double interestRate){
        this.annualInterestRate = interestRate;
    }
    Date getDateCreated(){
        return dateCreated;
    }
    public double getMonthlyInterestRate(){
        return annualInterestRate / 12.0;
    }
    public double getMonthlyInterest(){
        return ((annualInterestRate / 1200.0) * balance);
    }
    public void withdraw(double amount){
        balance -= amount;
    }
    public void deposit(double amount){
        balance += amount;
    }
    @Override
    public String toString() {
        return "Account [accountNumber=" + getId() + ", balance=" + balance + ", interestRate=" + annualInterestRate + "]";
    }

}
