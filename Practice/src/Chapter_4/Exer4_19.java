package Chapter_4;
import java.util.Scanner;

public class Exer4_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first 9 digits of ISBN as integer:");
        String isbnS = sc.next();
        int isbn = Integer.parseInt(isbnS);
        int d1 = isbn / 100000000;
        int remainder = isbn % 1000000000;
        int d2 = remainder / 10000000;
        remainder = remainder % 10000000;
        int d3 = remainder / 1000000;
        remainder = remainder % 1000000;
        int d4 = remainder / 100000;
        remainder = remainder % 100000;
        int d5 = remainder / 10000;
        remainder = remainder % 10000;
        int d6 = remainder / 1000;
        remainder = remainder % 1000;
        int d7 = remainder / 100;
        remainder = remainder % 100;
        int d8 = remainder / 10;
        remainder = remainder % 10;
        int d9 = remainder;
        int sum = (d1 + d2 * 2 + d3 * 3 + d4 * 4 + d5 * 5 + d6 * 6 + d7 * 7 + d8 * 8 + d9 *9) % 11;
        if (sum == 10) {
            System.out.println("ISBN is: "+ d1+d2+d3+d4+d5+d6+d7+d8+d9+"X");
        }
        else
            System.out.println("ISBN is: "+ d1+d2+d3+d4+d5+d6+d7+d8+d9+sum);
    }
}
