package Chapter_2;
import java.util.Scanner;

public class Exer2_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter weight in pounds: ");
        double weight = sc.nextDouble();
        System.out.println("Enter height in inches: ");
        double height = sc.nextDouble();
        double kilograms = weight * 0.45359237;
        double meters = height * 0.0254;
        double bMI = kilograms / (meters *  meters);
        System.out.printf("BMI is %.3f" , bMI);
    }
}
