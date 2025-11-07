package Chapter_3;
import java.util.Scanner;

public class Exer3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the three coefficients of a quadratic equation: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = b*b - 4*a*c;
        double r1, r2;
        if (d >= 0){
            r1 = (-b + Math.sqrt(d))/(2 * a);
            r2 = (-b - Math.sqrt(d))/(2 * a);
            if (r1 == r2){
                System.out.println("The equation has one root :" + r1);
            }
            else
                System.out.println("The equation has two roots :" + r1 + " and " + r2);
        }
        else
            System.out.println("The equation has no real roots.");
    }
}
