package Chapter_4;
import java.util.Scanner;

public class Exer4_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a letter: ");
        char copy = sc.next().charAt(0);
        char ch = Character.toUpperCase(copy);
        if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println(copy + " is a vowel.");
        } else if (ch >= 'B' && ch <= 'Z') {
            System.out.println(copy + " is a consonant.");
        }
        else
            System.out.println("Invalid input.");


    }
}
