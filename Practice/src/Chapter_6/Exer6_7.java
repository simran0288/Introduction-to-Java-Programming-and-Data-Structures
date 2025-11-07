package Chapter_6;

import java.util.Scanner;

public class Exer6_7 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter investment amount: ");
            double amount = input.nextDouble();
            System.out.println("Enter annual interest rate: ");
            double rate = input.nextDouble();
            double monthlyInterestRate = rate / 1200;
            System.out.println("Years    Future Value");
            for (int i = 1; i <= 30; i++) {
                System.out.printf("%2d %13.2f%n", i, futureInvestmentValue(amount,monthlyInterestRate,i));
            }
        }
    public static double futureInvestmentValue(
            double investmentAmount, double monthlyInterestRate,int years){
        double futureInvestmentAmount = investmentAmount * Math.pow((1 + monthlyInterestRate), years*12);
        return futureInvestmentAmount;
    }
}
