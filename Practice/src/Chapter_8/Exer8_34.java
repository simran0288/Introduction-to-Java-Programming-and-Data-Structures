package Chapter_8;

import java.util.Arrays;

public class Exer8_34 {
    public static void main(String[] args) {
        double[][] points = {{1.5, 2.5},{ -3, 4.5},{ 5.6 ,-7 },{6.5, -7},{ 8, 1},{ 10, 2.5}};
        System.out.println(Arrays.toString(getRightmostLowestPoint(points)));
    }
    public static double[] getRightmostLowestPoint(double[][] points){
        double[] rightMostLowest = new double[2];
        rightMostLowest = points[0];
        for (int i = 0; i < points.length; i++){
            for (int j = 0; j < 2; j++){
                if (points[i][1] < rightMostLowest[1])
                    rightMostLowest = points[i];
                else if (points[i][1] == rightMostLowest[1])
                    if (points[i][0] > rightMostLowest[0])
                        rightMostLowest = points[i];
            }
        }
        return rightMostLowest;
    }
}
