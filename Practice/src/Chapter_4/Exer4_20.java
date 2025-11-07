package Chapter_4;
import java.util.Scanner;

public class Exer4_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int length = s.length();
        char char1 = s.charAt(0);
        System.out.println("The length of the string is: " + length);
        System.out.println("The first character of the string is: " + char1);
    }
}
