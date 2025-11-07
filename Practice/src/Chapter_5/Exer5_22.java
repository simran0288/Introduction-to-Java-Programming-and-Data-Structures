package Chapter_5;
import java.util.Scanner;

public class Exer5_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter loan amount: ");
        double loanAmount = sc.nextDouble();
        System.out.println("Enter number of years: ");
        int years = sc.nextInt();
        System.out.println("Enter annual interest rate: ");
        double interestRate = sc.nextDouble();
        double monthlyInterestRate = interestRate / 1200;
        double monthlyPayment = loanAmount * monthlyInterestRate / (1
                - 1 / Math.pow(1 + monthlyInterestRate, years * 12));
        double balance = loanAmount;
        double total = (years * 12) * monthlyPayment;
        System.out.printf("Monthly payment: $%.2f%n" , monthlyPayment);
        System.out.printf("Total payment: $%.2f%n" , total);
        System.out.printf("%-9s %-9s %-9s %-9s%n", "Payment#", "Interest", "Principal", "Balance");
        for (int i = 1; i <= years * 12; i++) {
            double monthlyInterest = monthlyInterestRate * balance;

            double monthlyPrincipal = monthlyPayment - monthlyInterest;
            balance -= monthlyPrincipal;
            System.out.printf("%-9d %8.2f %9.2f %9.2f%n", i, monthlyInterest, monthlyPrincipal, balance);

        }
    }
}
