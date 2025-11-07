package Chapter_7;
import java.util.Scanner;
public class Exer7_25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter coefficient a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter coefficient b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter coefficient c: ");
        double c = scanner.nextDouble();

        // Prepare arrays for equation coefficients and roots
        double[] eqn = {a, b, c};
        double[] roots = new double[2];

        // Solve quadratic equation
        int numRoots = solveQuadratic(eqn, roots);

        // Display results
        System.out.println("Number of real roots: " + numRoots);
        if (numRoots > 0) {
            System.out.print("Roots: ");
            for (int i = 0; i < numRoots; i++) {
                System.out.print(roots[i] + " ");
            }
            System.out.println();
        }
    }

    public static int solveQuadratic(double[] eqn, double[] roots) {
        double a = eqn[0];
        double b = eqn[1];
        double c = eqn[2];
        double d = b * b - 4 * a * c;
        if (d > 0) {
            roots[0] = (-b + Math.sqrt(d)) / (2 * a);
            roots[1] = (-b - Math.sqrt(d)) / (2 * a);
            return 2;
        } else if (d == 0) {
            roots[0] = (-b + Math.sqrt(d)) / (2 * a);
            return 1;
        } else return 0;
    }
}
