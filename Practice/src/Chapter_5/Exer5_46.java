package Chapter_5;
import java.util.Scanner;

public class Exer5_46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = sc.nextLine();
        for (int i = input.length() -1; i >= 0; i--) {
            System.out.print(input.charAt(i));
        }
    }
}
