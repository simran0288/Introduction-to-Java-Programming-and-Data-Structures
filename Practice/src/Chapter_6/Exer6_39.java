package Chapter_6;

import java.util.Scanner;

public class Exer6_39 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three points for p0, p1, and p2: ");
        double x0 = input.nextDouble();
        double y0 = input.nextDouble();
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        if (onTheLineSegment(x0, y0, x1, y1, x2, y2)) {
            System.out.println("The point is on the line segment");
        }
        else if (onTheSameLine(x0, y0, x1, y1, x2, y2)) {
            System.out.println("The point is on the same line ");
        }
        else if (leftOfTheLine(x0, y0, x1, y1, x2, y2)) {
            System.out.println("The point is on the left side of the line segment");
        }
        else if (rightOfTheLine(x0, y0, x1, y1, x2, y2)) {
            System.out.println("The point is on the right side of the line segment");
        }

    }
    public static boolean leftOfTheLine(double x0, double y0, double x1, double y1, double x2, double y2){
        double decider = (x1 - x0)*(y2 - y0) - (x2 - x0)*(y1 - y0);
        return (decider > 0);
    }
    public static boolean rightOfTheLine(double x0, double y0, double x1, double y1, double x2, double y2){
        double decider = (x1 - x0)*(y2 - y0) - (x2 - x0)*(y1 - y0);
        return (decider < 0);
    }
    public static boolean onTheSameLine(double x0, double y0, double x1, double y1, double x2, double y2){
        double decider = (x1 - x0)*(y2 - y0) - (x2 - x0)*(y1 - y0);
        return (decider == 0);
    }
    public static boolean onTheLineSegment(double x0, double y0, double x1, double y1, double x2, double y2){
        double decider = (x1 - x0)*(y2 - y0) - (x2 - x0)*(y1 - y0);
        if (decider == 0){
            if ((x2 >= x0 && x2 <= x1 && y2 >= y0 && y2 <= y1) || (x2 >= x1 && x2 <= x0 && y2 >= y1 && y2 <= y0)){
                return true;
            }
        }
        return false;
    }
}
