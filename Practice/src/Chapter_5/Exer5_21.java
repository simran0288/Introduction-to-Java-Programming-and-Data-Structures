package Chapter_5;
import java.util.Scanner;

public class Exer5_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter loan amount");
        double loanAmount = sc.nextDouble();
        System.out.println("Enter loan period in years");
        int loanPeriod = sc.nextInt();
        double monthlyPayment ;
        double totalPayment;
        double increment = 0.125;
        System.out.println("Interest Rate     Monthly Payment     Total Payment");
        for (double i = 5; i <= 8; i += increment) {
            double monthlyInterestRate = i / 1200.0;
            monthlyPayment = loanAmount * monthlyInterestRate / (1
                    - 1 / Math.pow(1 + monthlyInterestRate, loanPeriod * 12));
            totalPayment = monthlyPayment * loanPeriod * 12;
            System.out.printf("%8.3f%%   %18.2f %16.2f\n", i, monthlyPayment, totalPayment);
        }
    }
}
