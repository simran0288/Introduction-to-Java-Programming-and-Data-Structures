package Chapter_5;
import java.util.Scanner;

public class Exer5_31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the initial deposit amount: ");
        double amount = sc.nextDouble();
        System.out.println("Please enter annual percentage yield: ");
        double annual = sc.nextDouble();
        double monthly = annual/1200;
        System.out.println(monthly);
        System.out.println("Enter maturity period (number of months): ");
        int months = sc.nextInt();
        double total =0;
        double fixed = amount;
        double newMonthly = amount;
        System.out.println("Month    CD Value");
        for (int i = 1; i <= months; i ++){
            total = newMonthly + (newMonthly * (monthly));
            newMonthly = total;

            System.out.printf("%2s      %.2f%n", i, total);}
    }
}
