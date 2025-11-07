package Chapter_2;
import java.util.Scanner;

public class Exer2_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the length of the side of a hexagon: ");
        double length = sc.nextDouble();
        double area = ((3 * Math.pow(3, 0.5)) * length * length) / 2  ;
        System.out.println("The area of the hexagon is " + area);
    }
}
