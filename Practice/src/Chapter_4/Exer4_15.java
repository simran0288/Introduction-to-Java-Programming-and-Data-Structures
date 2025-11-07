package Chapter_4;
import java.util.Scanner;

public class Exer4_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a letter: ");
        char ch = sc.next().charAt(0);
        char copy = Character.toLowerCase(ch);
        int number = 0;
        if (copy >= 'a' && copy <= 'z') {
            if (copy <= 'c')
                number = 2;
            else if (copy <= 'f')
                number = 3;
            else if (copy <= 'i')
                number = 4;
            else if (copy <= 'l')
                number = 5;
            else if (copy <= 'o')
                number = 6;
            else if (copy <= 's')
                number = 7;
            else if (copy <= 'v')
                number = 8;
            else if (copy <= 'z')
                number = 9;
        }
        if (number != 0 )
            System.out.println("The corresponding number is: " + number);
        else
            System.out.println("The input is invalid");
    }
}
