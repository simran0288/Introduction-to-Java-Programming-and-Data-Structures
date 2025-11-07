package Chapter_2;
import java.util.Scanner;

public class Exer2_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your monthly savings amount: ");
        double monthlySaving = sc.nextDouble();
        double monthlyInterestRate = 0.00417;
        double savingAfterOneMonth = monthlySaving * (1 + monthlyInterestRate);
        double savingAfterTwoMonths = (monthlySaving + savingAfterOneMonth) * (1 + monthlyInterestRate);
        double savingAfterThreeMonths = (monthlySaving + savingAfterTwoMonths) * (1 + monthlyInterestRate);
        double savingAfterFourMonths = (monthlySaving + savingAfterThreeMonths) * (1 + monthlyInterestRate);
        double savingAfterFiveMonths = (monthlySaving + savingAfterFourMonths) * (1 + monthlyInterestRate);
        double savingAfterSixMonths = (monthlySaving + savingAfterFiveMonths) * (1 + monthlyInterestRate);
        System.out.println(savingAfterSixMonths);
    }
}
