package Chapter_4;
import java.util.Scanner;

public class Exer4_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of a hexagon: ");
        double side = sc.nextDouble();
        double area = 6 * side * side / (4 * Math.tan(Math.PI / 6));
        System.out.println("The area of the hexagon is " + area);
    }
}
