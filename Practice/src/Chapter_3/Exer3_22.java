import java.util.Scanner;

public class Exer3_22 {
    public static void main(String[] args) {
        System.out.println("Enter two coordinates of a point: ");
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double radius = 10;
        double distance = Math.sqrt(Math.pow(x - 0, 2) + Math.pow(y - 0, 2));
        if (distance < radius) {
            System.out.println("The point is inside the circle");
        }
        else if (distance == radius) {
            System.out.println("The point is on the circle");

        }
        else {
            System.out.println("The point is outside the circle");
        }

    }
}
