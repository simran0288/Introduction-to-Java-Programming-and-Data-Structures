package Chapter_8;

import java.util.Scanner;

public class Exer8_32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coordinates of three points separated " +
                "by spaces like x1 y1 x2 y2 x3 y3: ");
        double[][] points = new double[3][2];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 2; j++){
                points[i][j] = sc.nextDouble();
            }
        }
        System.out.println(getTriangleArea(points));
    }
    public static double getTriangleArea(double[][] points){
        double x1 = points[0][0];
        double y1 = points[0][1];
        double x2 = points[1][0];
        double y2 = points[1][1];
        double x3 = points[2][0];
        double y3 = points[2][1];
        double side1 = Math.sqrt(Math.pow((x2-x1),2) + Math.pow((y2-y1), 2));
        double side2 = Math.sqrt(Math.pow((x3-x2),2) + Math.pow((y3-y2), 2));
        double side3 = Math.sqrt(Math.pow((x3-x1),2) + Math.pow((y3-y1),2));
        double s = (side1 + side2 + side3)/2.0;
        if (s * (s-side1) < 0 || (s-side2) < 0 || (s-side3) < 0)
            return 0;
        double area =  Math.sqrt(s * (s-side1) * (s-side2) * (s-side3));
        return area;

    }
}
