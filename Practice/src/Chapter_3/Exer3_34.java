import java.util.Scanner;

public class Exer3_34 {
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
    if ((decider == 0) && (((x2 >= x1 && x2 <= x0) || (x2 >= x0 && x2 <= x1)) && ((y2 >= y1 && y2 <= y0)  || (y2 >= y0 && y2 <= y1)))){
        System.out.println("("+x2+", "+y2+") is on the line segment from ("+x0+", " +y0+") to ("+x1+", " +y1+")");}
    else
        System.out.println("("+x2+", "+y2+") is not on the line segment from ("+x0+", " +y0+") to ("+x1+", " +y1+")");
    }
}
