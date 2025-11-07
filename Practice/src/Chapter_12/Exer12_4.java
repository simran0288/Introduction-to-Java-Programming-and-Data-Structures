package Chapter_12;
import java.util.Date;

public class Exer12_4 {
    public static void main(String[] args) {
        try {
            // Create a Loan object with specified values
            Loan loan1 = new Loan(-5.5, 30, 200000); // 5.5% interest, 30 years, $200,000 loan

            // Display loan details
            System.out.println("Loan Details:");
            System.out.println("Annual Interest Rate: " + loan1.getAnnualInterestRate() + "%");
            System.out.println("Number of Years: " + loan1.getNumberOfYears());
            System.out.println("Loan Amount: $" + loan1.getLoanAmount());
            System.out.println("Loan Date: " + loan1.getLoanDate());

            // Display calculated payments
            System.out.println("\nMonthly Payment: $" + loan1.getMonthlyPayment());
            System.out.println("Total Payment: $" + loan1.getTotalPayment());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

class Loan {
    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;
    private Date loanDate;

    /** Default constructor */
    public Loan() {
        this(2.5, 1, 1000); // Default values
    }

    /** Constructor with specified annual interest rate, number of years, and loan amount */
    public Loan(double annualInterestRate, int numberOfYears, double loanAmount) {
        if (annualInterestRate <= 0 || numberOfYears <= 0 || loanAmount <= 0)
            throw new IllegalArgumentException("Annual interest rate, number of years, and loan amount must be positive values.");
        else {
            this.annualInterestRate = annualInterestRate;
            this.numberOfYears = numberOfYears;
            this.loanAmount = loanAmount;
            this.loanDate = new Date(); // Set loan date to current date
        }
    }

    /** Return annualInterestRate */
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    /** Set a new annualInterestRate */
    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    /** Return numberOfYears */
    public int getNumberOfYears() {
        return numberOfYears;
    }

    /** Set a new numberOfYears */
    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    /** Return loanAmount */
    public double getLoanAmount() {
        return loanAmount;
    }

    /** Set a new loanAmount */
    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    /** Find monthly payment */
    public double getMonthlyPayment() {
        double monthlyInterestRate = annualInterestRate / 1200;
        double monthlyPayment = loanAmount * monthlyInterestRate /
                (1 - Math.pow(1 + monthlyInterestRate, -numberOfYears * 12));
        return monthlyPayment;
    }

    /** Find total payment */
    public double getTotalPayment() {
        return getMonthlyPayment() * numberOfYears * 12;
    }

    /** Return loan date */
    public Date getLoanDate() {
        return loanDate;
    }
}
