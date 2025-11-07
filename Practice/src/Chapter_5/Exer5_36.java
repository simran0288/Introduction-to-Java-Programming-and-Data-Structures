package Chapter_5;
import java.util.Scanner;

public class Exer5_36{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first 9 digits of ISBN as integer:");
        String isbn = sc.nextLine();
        int digit;
        int sum = 0;
        for (int i = 1; i <= 9; i++) {
            digit = Character.getNumericValue(isbn.charAt(i - 1));
            System.out.print(digit);
            sum += digit * i;
        }
        int average = sum % 11;
        if (average == 10) {
            System.out.println("X");
        }
        else
            System.out.println(average);
    }
}
