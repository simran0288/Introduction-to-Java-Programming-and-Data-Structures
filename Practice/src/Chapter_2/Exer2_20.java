package Chapter_2;
import java.util.Scanner;

public class Exer2_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter balance and interest rate (e.g., 3 for 3%): ");
        double balance = sc.nextDouble();
        double interestRate = sc.nextDouble();
        double interest = balance * (interestRate/1200);
        System.out.println("Your interest is $" + interest);
    }
}
