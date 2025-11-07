package Chapter_3;
import java.util.Scanner;

public class Exer3_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a, b, c, d, e, f: ");
        float a = input.nextFloat();
        float b = input.nextFloat();
        float c = input.nextFloat();
        float d = input.nextFloat();
        float e = input.nextFloat();
        float f = input.nextFloat();
        if (a * d - b * c == 0) {
            System.out.println("The equation has no solution.");
        } else {
            float x = (d * e - b * f) / (a * d - b * c);
            float y = (a * f - c * e) / (a * d - b * c);
            System.out.printf("x = %.2f%n", x);
            System.out.printf("y = %.2f%n", y);
        }
    }
}
