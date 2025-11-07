package Chapter_11;

import java.util.ArrayList;
import java.util.Date;

public class Exer11_8 {
    public static void main(String[] args) {
        Account acc = new Account(1122, 1000);
        acc.setAnnualInterestRate(1.5);
        acc.name = "George";
        acc.deposit(30);
        acc.deposit(40);
        acc.deposit(50);
        acc.withdraw(5);
        acc.withdraw(4);
        acc.withdraw(2);
        System.out.println(acc);
    }
}
class Account {
    private int id = 0;
    private double balance = 0;
    private double annualInterestRate = 0;
    private Date dateCreated = new Date();
    String name;
    private ArrayList<Transaction> transactions;

    public Account(int newId, double newBalance) {
        this.id = newId;
        this.balance = newBalance;
        this.transactions = new ArrayList<>();
    }

    public Account(String namee, int newId, double newBalance) {
        name = namee;
        this.id = newId;
        this.balance = newBalance;
        this.transactions = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setId(int newId) {
        this.id = newId;
    }

    public void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    public void setAnnualInterestRate(double interestRate) {
        this.annualInterestRate = interestRate;
    }

    Date getDateCreated() {
        return dateCreated;
    }

    public double getMonthlyInterestRate() {
        return annualInterestRate / 12.0;
    }

    public double getMonthlyInterest() {
        return ((annualInterestRate / 1200.0) * balance);
    }

    public void withdraw(double amount) {
        balance -= amount;
        Transaction trans = new Transaction('W', amount,  "Withdrew money");
        transactions.add(trans);
    }

    public void deposit(double amount) {
        balance += amount;
        Transaction trans = new Transaction('D', amount,  "Deposited money");
        transactions.add(trans);
    }

    @Override
    public String toString() {
        return "Account{" +
                "balance=" + balance +
                ", annualInterestRate=" + annualInterestRate +
                ", name='" + name + '\'' +
                ", transactions=" + transactions +
                '}';
    }
}
class Transaction{
    final char WITHDRAWAL = 'W';
    final char DEPOSIT = 'D';
    Date date;
    char type;
    double amount;
    String description;
    public Transaction(char type, double amount, String description){
        this.date = new Date();
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date=" + date +
                ", type=" + type +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                '}';
    }
}

