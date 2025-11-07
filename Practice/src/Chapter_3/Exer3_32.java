package Chapter_3;
import java.util.Scanner;

public class Exer3_32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coordinates of three points for p0, p1, and p2: ");
        double x0 = sc.nextDouble();
        double y0 = sc.nextDouble();
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double decider = (x1 - x0)*(y2 - y0) - (x2 - x0)*(y1 - y0);
        if (decider > 0) {
            System.out.println("p2 is on the left side of the line.");
        }
        else if (decider < 0) {
            System.out.println("p2 is on the right side of the line.");
        }
        else {
            System.out.println("p1 is on the same line.");
        }
    }
}
