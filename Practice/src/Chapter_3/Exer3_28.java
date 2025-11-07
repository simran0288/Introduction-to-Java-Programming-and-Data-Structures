import java.sql.SQLOutput;
import java.util.Scanner;

public class Exer3_28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first rectangle's center x-, y-coordinates, width, and height: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        double width1 = input.nextDouble();
        double height1 = input.nextDouble();
        double x3 = x1 - width1/2;
        double x5 = x1 + width1/2;
        double y3 = y1 - height1/2;
        double y5 = y1 + height1/2;
        System.out.println("Enter second rectangle’s center x-, y-coordinates, width, and height: ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        double width2 = input.nextDouble();
        double height2 = input.nextDouble();
        double x7 = x2 - width2/2;
        double y7 = y2 - height2/2;
        double x9 = x2 + width2/2;
        double y9 = y2 + height2/2;
        if (x2 >= x3 && x5 >= x2 && y2 >= y3 && y5 >= y2) {
            if (x7 >= x3 && x9 <= x5 && y7 >= y3 && y9 <= y5) {
                System.out.println("Rectangle 2 is inside rectangle 1.");
                System.exit(0);
            }
        }
        if ( (x7 >= x3 && x7 <= x5) || (x9 >= x3 && x9 <= x5)){
            if ((y7 >= y3 && y7 <= y5) || (y9 >= y3 && y9 <= y5)){
                System.out.println("Rectangle 2 overlaps rectangle 1.");
                System.exit(0);
                }
            }

            else
                System.out.println("Rectangle 2 does not overlap rectangle 1.");
        }
    }

