import java.util.Scanner;

public class Exer3_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a three-digit integer: ");
        int integer = sc.nextInt();
        int digit1 = integer/100;
        int remainder = integer%100;
        int digit2 = remainder/10;
        int digit3 = remainder%10;
        if (digit1 == digit3)
            System.out.println(integer+" is a palindrome.");
        else
            System.out.println(integer+" is not a palindrome.");
    }
}
