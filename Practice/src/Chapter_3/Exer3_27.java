import java.util.Scanner;

public class Exer3_27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a point’s x- and y-coordinates: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double slope = -0.5;
        double y = slope * x2 + 100;
        if (x2 < 0 || y2 < 0 ){
            System.out.println("The point is not in the triangle ");
            System.exit(0);
        }
        if (y2 <= y){
            System.out.println("The point is in the triangle ");
        }
        else
            System.out.println("The point is not in the triangle ");
    }
}
