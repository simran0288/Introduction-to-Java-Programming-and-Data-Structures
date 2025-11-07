import java.util.Scanner;

public class Exer3_23 {
    public static void main(String[] args) {
        System.out.println("Enter two coordinates of a point: ");
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double width = 5;
        double height = 2.5;
        double horizontalDistance;
        double verticalDistance;
        if (x>=0){
            horizontalDistance = x - 0;
        }
        else
            horizontalDistance = 0 - x;
        if (y>=0){
            verticalDistance = y - 0;
        }
        else verticalDistance = 0 - y;
        if (horizontalDistance <= width && verticalDistance <= height){
            System.out.println("The point is inside the rectangle.");
        }
        else{
            System.out.println("The point is outside the rectangle.");
        }
    }
}
