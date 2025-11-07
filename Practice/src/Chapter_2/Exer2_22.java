package Chapter_2;
import java.util.Scanner;

public class Exer2_22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an amount as integer where last two digits represent cents, " +
                "for example 1156 represents 11 dollars and 56 cents: ");
        int amount = input.nextInt();
        int dollars = amount / 100;
        int remainingAmount = amount % 100;
        int quarters = remainingAmount / 25;
        remainingAmount = remainingAmount % 25;
        int dimes = remainingAmount / 10;
        remainingAmount = remainingAmount % 10;
        int nickels = remainingAmount / 5;
        remainingAmount = remainingAmount % 5;
        int pennies = remainingAmount;
        System.out.println("Your amount consists of: ");
        System.out.println(dollars + " dollars");
        System.out.println(quarters + " quarters");
        System.out.println(dimes + " dimes");
        System.out.println(nickels + " nickels");
        System.out.println(pennies + " pennies");
    }
}
