package Chapter_13;

import java.util.Scanner;

public class Exer13_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the three coefficients of a quadratic equation: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = b * b - 4 * a * c;
        double r1, r2;
        Complex complexNum;
        if (d >= 0) {
            r1 = (-b + Math.sqrt(d)) / (2 * a);
            r2 = (-b - Math.sqrt(d)) / (2 * a);
            if (r1 == r2) {
                System.out.println("The equation has one root :" + r1);
            } else
                System.out.println("The equation has two roots :" + r1 + " and " + r2);
        } else {
            double a1 = (-1 * b) / (2 * a);
            double b1 = Math.sqrt(-1 * (b * b - 4 * a * c)) / (2 * a);
            Complex com = new Complex(a1, b1);
            System.out.println("The roots are " + com);
        }
    }
}
