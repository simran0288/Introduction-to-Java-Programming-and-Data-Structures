package Chapter_2;
import java.util.Scanner;

public class Exer2_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter speed in meters per second: ");
        double v = sc.nextDouble();
        System.out.println("Please enter acceleration in meters per second squared: ");
        double a = sc.nextDouble();
        double length = v * v / (2 * a);
        System.out.printf("The minimum runway length for this airplane is %.3f" , length);
    }
}
