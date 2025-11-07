import java.util.Scanner;

public class Exer3_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three edges of a triangle: ");
        double side1 = sc.nextDouble();
        double side2 = sc.nextDouble();
        double side3 = sc.nextDouble();
        if ((side1 + side2 > side3) && (side2 + side3 > side1) && (side1 + side3 > side2)) {
            double perimeter = side1 + side2 + side3;
            System.out.println("Perimeter is: " + perimeter);
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
