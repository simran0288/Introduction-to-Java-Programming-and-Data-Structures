package Chapter_4;
import java.util.Scanner;

public class Exer4_26 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an amount: ");
        String amountString = input.nextLine();
        int decimal = amountString.indexOf(".");
        if (decimal == -1){
            System.out.println("Your amount consists of: ");
            System.out.println(amountString + " dollars");
        }
        else{
            int dollars = Integer.parseInt(amountString.substring(0, decimal));
            int cents = Integer.parseInt(amountString.substring(decimal + 1));
        int remainingAmount = cents;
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
    }}
}
