package Chapter_4;
import java.util.Scanner;

public class Exer4_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an ASCII code: ");
        int code = sc.nextInt();
        char ascii = (char) code;
        System.out.println(ascii);
    }
}
