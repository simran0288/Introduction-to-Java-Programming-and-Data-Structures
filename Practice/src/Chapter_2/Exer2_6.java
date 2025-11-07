package Chapter_2;
import java.util.Scanner;

public class Exer2_6 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number between 0 and 1000.");
        int number = input.nextInt();
        int firstDigit, secondDigit, thirdDigit, forthDigit;
        firstDigit = number / 100;
        secondDigit = number % 100;
        thirdDigit = secondDigit / 10;
        forthDigit = secondDigit % 10;
        int sum = firstDigit + thirdDigit + forthDigit;
        System.out.println("Sum of all digits = "+sum);
    }
}
