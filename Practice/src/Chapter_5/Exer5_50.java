package Chapter_5;
import java.util.Scanner;

public class Exer5_50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = sc.nextLine();
        char ch;
        int counter = 0;
        for (int i = 0; i < input.length(); i++) {
            ch = input.charAt(i);
            if (Character.compare(ch, 'A') >= 0 && Character.compare(ch, 'Z') <= 0) {
                counter++;
            }
        }
        System.out.println("The number of uppercase letters is "+counter);
    }
}
