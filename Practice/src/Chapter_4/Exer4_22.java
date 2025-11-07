package Chapter_4;
import java.util.Scanner;

public class Exer4_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s1 = sc.nextLine();
        System.out.println("Enter second string: ");
        String s2 = sc.nextLine();
        if (s1.contains(s2))
            System.out.println("Yes, " + s2 + " is substring of " + s1);
        else
            System.out.println("No, " + s2 + " is not substring of " + s1);
    }
}
