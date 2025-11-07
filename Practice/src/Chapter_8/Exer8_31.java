package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1, y1, x2, y2, x3, y3, x4, y4: ");
        double[][] points = new double[4][2];
        for (int i = 0; i < 4; i++){
            for (int j  = 0; j < 2; j++){
                points[i][j] = sc.nextDouble();
            }
        }
        System.out.println(Arrays.toString(getIntersectingPoint(points)));
    }
    public static double[] getIntersectingPoint(double[][] points){
        double[] sol = new double[2];
        double x1 = points[0][0];
        double y1 = points[0][1];
        double x2 = points[1][0];
        double y2 = points[1][1];
        double x3 = points[2][0];
        double y3 = points[2][1];
        double x4 = points[3][0];
        double y4 = points[3][1];
        double a = y1 - y2;
        double b = -(x1 - x2);
        double c = (y3 - y4);
        double d = -(x3 - x4);
        if (a * d - b * c == 0){
            return null;
        }
        double e = (y1 -y2) * x1 - (x1 -x2) * y1;
        double f = (y3 -y4) * x3 - (x3 -x4) * y3;
        sol[0] = (d * e - b * f) / (a * d - b * c);
        sol[1] = (a * f - c * e) / (a * d - b * c);
        return sol;
    }
}
