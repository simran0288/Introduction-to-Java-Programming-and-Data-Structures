package Chapter_2;

import java.util.Scanner;
public class Exer2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the radius of cylinder: ");
        double radius = sc.nextDouble();
        System.out.print("Please enter the height of cylinder: ");
        double height = sc.nextDouble();
        double area = Math.PI * radius * radius;
        double volume = area * height;
        System.out.printf("Area of cylinder is %.2f%n" , area);
        System.out.printf("Volume of cylinder is %.2f" , volume);

    }
}
