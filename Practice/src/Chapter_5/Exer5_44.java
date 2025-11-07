package Chapter_5;
import java.util.Scanner;

public class Exer5_44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int n = sc.nextInt();
        for (int i = 15; i >= 0; i--) {
            System.out.print((n>>i)&1);
        }
    }
}
