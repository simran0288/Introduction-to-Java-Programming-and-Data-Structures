package Chapter_6;

import java.util.Scanner;

public class Exer6_19 {
    public static void main(String[] args) {
        System.out.println("Enter three side of a triangle: ");
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        input.close();
        if (isValid(a, b, c)) {
            System.out.println("The area of the triangle is " + area(a, b, c));
        }
        else {
            System.out.println("Invalid input");
        }
    }
    public static boolean isValid(
            double side1, double side2, double side3){
        if (side1 + side2 > side3 && side1 + side3 > side2 && side2 + side3 > side1){
            return true;
        }
        return false;
    }
    public static double area(
            double side1, double side2, double side3){
        double s = (side1 + side2 + side3)/2.0;

        double area = Math.sqrt(s * (s-side1) * (s-side2) * (s-side3));
        return area;
    }
}
