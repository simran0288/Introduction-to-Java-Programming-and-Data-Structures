package Chapter_4;
import java.util.Scanner;

public class Exer4_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a hex digit: ");
        char hex = sc.next().charAt(0);
        int number = (int) hex;
        boolean valid = false;
        String binary = "";
        if (number >= 65 && number <= 70) {
            valid = true;
            number = number - 65 + 10;
        }
        else if (number >= 97 && number <= 102) {
            valid = true;
            number = number - 97 + 10;
        }
        else if (number >= 48 && number <= 57) {
            valid = true;
            number = number - 48;
        }
        if (valid == false) {
            System.out.println("Invalid hex digit");
            System.exit(0);
        }
        String binaryString = Integer.toBinaryString(number);
        System.out.println(binaryString);
    }
}
