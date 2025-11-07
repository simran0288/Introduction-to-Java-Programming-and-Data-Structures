package Chapter_2;
import java.util.Scanner;

public class Exer2_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter investment amount, annual interest rate, and number of years.");
        double investmentAmount = sc.nextDouble();
        double annualInterestRate = sc.nextDouble();
        double monthlyInterestRate = annualInterestRate / 1200;
        double years = sc.nextDouble();
        double futureInvestmentAmount = investmentAmount * Math.pow((1 + monthlyInterestRate), years*12);
        System.out.printf("Future Investment Amount is $%.4f " , futureInvestmentAmount);
    }
}
