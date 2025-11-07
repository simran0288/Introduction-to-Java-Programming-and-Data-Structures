package Chapter_2;
import java.util.Scanner;
public class Exer2_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the subtotal: ");
        float subtotal = input.nextFloat();
        System.out.println("Please enter the gratuity rate: ");
        float rate = input.nextFloat();
        float gratuity = subtotal * (float) (rate/100.0);
        float total = subtotal + gratuity;
        System.out.printf("Your gratuity is $%.2f%n", gratuity);
        System.out.printf("Your total is %.2f", total);
    }
}
