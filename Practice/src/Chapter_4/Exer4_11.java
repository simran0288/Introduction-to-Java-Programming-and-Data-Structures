package Chapter_4;
import java.util.Scanner;

public class Exer4_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal value (0 to 15) ");
        int decimal = sc.nextInt();
        String hex;
        if (decimal >= 0 && decimal <= 9) {
            hex = Character.toString(decimal) ;
            System.out.println(hex);
        } else if (decimal >= 10 && decimal <= 15) {
            hex = Character.toString((char) (decimal - 10 + 'A'));
        System.out.println(hex);}
        else {
            System.out.println("Invalid input");
        }
    }
}
