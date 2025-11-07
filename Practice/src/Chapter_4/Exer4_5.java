package Chapter_4;
import java.util.Scanner;

public class Exer4_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sides of a polygon: ");
        int n = sc.nextInt();
        System.out.println("Enter the length of a side of a polygon: " );
        double s = sc.nextDouble();
        double area = n * s * s / (4 * Math.tan(Math.PI / n));
        System.out.println("The area of the polygon is " + area);
    }
}
