package Chapter_8;

import java.util.Arrays;

public class Exer8_21 {
    public static void main(String[] args) {
        double[][] points = {{2.5, 5}, {5.1, 3}, {1, 9}, {5.4, 54}, {5.5, 2.1}};
        System.out.println(Arrays.toString(distance(points)));
    }

    public static double[] distance(double[][] points) {
        double[] distances = new double[points.length ];
        double distance = 0.0;
        for (int i = 0; i < points.length; i++) {
            distance = 0.0;
            for (int j = 0; j < points.length; j++) {
                distance += Math.sqrt((Math.pow(points[i][0] - points[j][0], 2) + (Math.pow(points[i][1] - points[j][1], 2))));
            }
            distances[i] = distance;
        }
        System.out.println(Arrays.toString(distances));
        double min = distances[0];
        int index = 0;
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] < min) {
                min = distances[i];
                index = i;
            }
        }
        double[] output = new double[3];
        output[0] = points[index][0];
        output[1] = points[index][1];
        output[2] = min;
        return output;
    }
}
