package Chapter_5;
import java.util.Scanner;

public class Exer5_47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first 12 digits of an ISBN-13 as a string: ");
        String isbn = sc.nextLine();
        String output = isbn;
        int sum = 0;
        if (isbn.length() == 12) {
        for (int i = 0; i < 12; i++) {
            int digit = Integer.parseInt(isbn.substring(i, i+1));
            if (i % 2 == 0) {
                sum += digit;}
            else
                sum += 3 * digit;}
        int lastDigit = 10 - sum % 10;
        if (lastDigit == 10)
            lastDigit = 0;
        output = output + lastDigit;
        System.out.println("The ISBN-13 number is "+output);}
        else {
            System.out.println(isbn+" is not a valid ISBN-12 number");
        }
    }
}
