import java.util.Scanner;

public class Exer3_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an amount in double, for example 11.56: ");
        double amount = sc.nextDouble();
        int cents = (int) (amount * 100);
        int dollars = cents / 100;
        int remaining = cents % 100;
        int quarters = remaining / 25;
        remaining = remaining % 25;
        int dimes = remaining / 10;
        remaining = remaining % 10;
        int nickel = remaining / 5;
        remaining = remaining % 5;
        int pennies = remaining;
        System.out.println("Your amount 11.56 consists of: ");
        if (dollars > 0){
            if (dollars > 1)
                System.out.println(dollars + " dollars");
            else
                System.out.println(dollars + " dollar");
        }
        if (quarters > 0){
            if (quarters > 1)
                System.out.println(quarters + " quarters");
            else
                System.out.println(quarters + " quarter");
        }
        if (dimes > 0){
            if (dimes > 1)
                System.out.println(dimes + " dimes");
            else
                System.out.println(dimes + " dime");
        }
        if (nickel > 0){
            if (nickel > 1)
                System.out.println(nickel + " nickels");
            else
                System.out.println(nickel + " nickel");
        }
        if (pennies > 0){
            if (pennies > 1)
                System.out.println(pennies + " pennies");
            else
                System.out.println(pennies + " penny");
        }
    }
}
