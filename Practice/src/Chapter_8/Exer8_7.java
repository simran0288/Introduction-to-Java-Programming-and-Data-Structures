package Chapter_8;


import java.util.Arrays;

public class Exer8_7 {
    public static void main(String[] args) {
        double[][] points = {{-1, 0, 3}, {-1, -1, -1}, {4, 1, 1}, {2, 0.5, 9}, {3.5, 2, -1}, {3, 1.5, 3}, {-1.5, 4, 2}, {5.5, 4, -0.5}};
        System.out.println(Arrays.deepToString(nearestPoints(points)));
    }
    public static double[][] nearestPoints(double[][] points){
        double[][] output = new double[2][3];
        double distance1 = Math.sqrt((Math.pow(points[1][0] - points[0][0], 2) + (Math.pow(points[1][1] - points[0][1], 2) )
        + (Math.pow(points[1][2] - points[0][2], 2))));
        output[0] = points[0];
        output[1] = points[1];
        for (int i = 0; i < points.length; i++){
            for (int j = i + 1; j < points.length ; j++){
                double distance = Math.sqrt((Math.pow(points[i][0] - points[j][0], 2) + (Math.pow(points[i][1] - points[j][1], 2) )
                        + (Math.pow(points[i][2] - points[j][2], 2))));
                if (distance < distance1){
                    output[0] = points[i];
                    output[1] = points[j];
                }

            }
        }
        return output;
    }
}
