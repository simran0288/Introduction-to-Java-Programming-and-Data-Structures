package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coordinates of polygon: ");
        double[][] points = new double[4][2];
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 2; j++){
                points[i][j] = sc.nextDouble();
            }
        }
        System.out.println(Arrays.toString(getTriangleAreas(points)));
    }
    public static double[] getIntersectingPoint(double[][] input){
        double[][] furthestPoints = findTwoFurthestPoints(input);
        double[][] left = removePair(input, furthestPoints);
        double[][] points = {furthestPoints[0], furthestPoints[1], left[0], left[1]};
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

    public static double[] getTriangleAreas(double[][] points){
        double[] areas = new double[points.length];
        double[] intersectingPoint = getIntersectingPoint(points);
        int index = 0;
        for (int i = 0 ; i < 4; i++) {
            int k = 0;
            if (i != 3)
                 k = i + 1;
            double x1 = points[i][0];
            double y1 = points[i][1];
            double x2 = points[k][0];
            double y2 = points[k][1];
            if (intersectingPoint != null){
            double x3 = intersectingPoint[0];
            double y3 = intersectingPoint[1];
            double side1 = Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
            double side2 = Math.sqrt(Math.pow((x3 - x2), 2) + Math.pow((y3 - y2), 2));
            double side3 = Math.sqrt(Math.pow((x3 - x1), 2) + Math.pow((y3 - y1), 2));
            double s = (side1 + side2 + side3) / 2.0;
            if (s * (s - side1) < 0 || (s - side2) < 0 || (s - side3) < 0) ;
            else {
                areas[index] = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
                index++;
            }}
        }
        return areas;
    }

    public static double[][] removePair(double[][] points, double[][] pairs) {
        int removeLength = points.length - pairs.length;
        double[][] output = new double[removeLength][2];
        int index = 0;
        for (int i = 0; i < points.length && output.length > 0; i++) {
            boolean found = false;
            double[] element = points[i];
            for (int k = 0; k < pairs.length; k++) {
                if (pairs[k] == element)
                    found = true;
            }
            if (!found) {
                output[index] = element;
                index++;
            }
        }
        return output;
    }
    public static double[][] findTwoFurthestPoints(double[][] points) {

        int index1 = 0;
        int index2 = 0;
        double[][] p = new double[2][2];
        double distance = 0;
        for (int i = 0; i < points.length - 1; i++) {
            for (int j = 1 + i; j < points.length; j++) {
                double tDistance =
                        distanceBetweenTwoPoints(points[i][0], points[i][1], points[j][0],points[j][1]);
                if (tDistance > distance) {
                    p[0] = points[i];
                    p[1] = points[j];
                    distance = tDistance;
                }
            }
        }
        return new double[][] {
                p[0],p[1]
        };
    }
    public static double distanceBetweenTwoPoints(double x1, double y1, double x2, double y2) {
        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }


}
