package Chapter_5;
import java.util.Scanner;

public class Exer5_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer:");
        int n = sc.nextInt();
        int remaining = n;
        int factor = 2;
        while (remaining > 1) {
            if (remaining % factor == 0) {
                System.out.print(factor + " ");
                remaining = remaining / factor;
            }
            else{
                factor++;
            }
        }
    }
}
