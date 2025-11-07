package Chapter_8;

import java.util.Arrays;

public class Exer8_8 {
    public static void main(String[] args) {
        double[][] points = {{0, 0}, {1, 1}, {-1, -1}, {2, 2}, {-2, -2}, {-3, -3}, {-4, -4}, {5, 5}};
        double[][][] output = allNearestPoints(points);
        for (int i = 0; i < output.length; i++){
                    System.out.println(Arrays.deepToString(output[i]));

        }
    }
    public static double[][][] allNearestPoints(double[][] points){
        double smallestDistance = smallestDistance(points);
        int length = 0;
        for (int i = 0; i < points.length; i++){
            for (int j = i + 1; j < points.length ; j++){
                double distance = Math.sqrt((Math.pow(points[i][0] - points[j][0], 2) + (Math.pow(points[i][1] - points[j][1], 2) )
                        ));
                if (distance == smallestDistance){
                    length++;
                }
            }
        }
        double[][][] output = new double[length][2][2];
        int index = 0;
        for (int i = 0; i < points.length; i++){
            for (int j = i + 1; j < points.length ; j++){
                double distance = Math.sqrt((Math.pow(points[i][0] - points[j][0], 2) + (Math.pow(points[i][1] - points[j][1], 2) )
                ));
                if (distance == smallestDistance){
                    output[index][0] = points[i];
                    output[index][1] = points[j];
                    index++;
                }
            }
        }
        return output;
    }
    public static double smallestDistance(double[][] points){
        double distance1 = Math.sqrt((Math.pow(points[1][0] - points[0][0], 2) + (Math.pow(points[1][1] - points[0][1], 2) )));
        for (int i = 0; i < points.length; i++){
            for (int j = i + 1; j < points.length ; j++){
                double distance = Math.sqrt((Math.pow(points[i][0] - points[j][0], 2) + (Math.pow(points[i][1] - points[j][1], 2) )));
                if (distance < distance1){
                    distance1 = distance;
                }

            }
        }
        return distance1;
    }
}
