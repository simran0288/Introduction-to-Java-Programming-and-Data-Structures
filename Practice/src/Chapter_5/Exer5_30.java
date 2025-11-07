package Chapter_5;
import java.util.Scanner;

public class Exer5_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter an amount: ");
        double amount = sc.nextDouble();
        System.out.println("Please enter annual interest rate: ");
        double annual = sc.nextDouble();
        double monthly = annual/1200;
        System.out.println(monthly);
        System.out.println("Enter the number of months: ");
        int months = sc.nextInt();
        double total =0;
        double fixed = amount;
        double newMonthly = 0;
        for (int i = 1; i <= months; i ++) {
            total = (fixed * (1 + monthly)) + (newMonthly * (1 + monthly));
            newMonthly = total;
        }
        System.out.println("Total amount after "+months+" months = $"+total);
    }
}
