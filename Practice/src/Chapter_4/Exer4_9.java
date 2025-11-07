package Chapter_4;
import java.util.Scanner;

public class Exer4_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        char ch = sc.next().charAt(0);
        int unicode = (int) ch;
        System.out.println("Unicode : " + unicode);
    }
}
