package Chapter_10;

import java.util.Scanner;

public class Exer10_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = 5;
        double[][] points = new double[length][2];
        for (int i = 0; i < length; i++){
            for (int j = 0; j < 2; j++)
                points[i][j] = sc.nextDouble();
        }
        MyRectangle2D obj = getRectangle(points);

        System.out.println(obj.getX());
        System.out.println(obj.getY());
        System.out.println(obj.getWidth());
        System.out.println(obj.getHeight());
    }
    public static MyRectangle2D getRectangle(double[][] points){
        double maxX = points[0][0];
        double minX = points[0][0];
        double maxY = points[0][1];
        double minY = points[0][1];
        for (int i = 0; i < points.length; i++){
            if (points[i][0] > maxX)
                maxX = points[i][0];
            else if (points[i][0] < minX)
                minX = points[i][0];
            if (points[i][1] > maxY)
                maxY = points[i][1];
            else if (points[i][1] < minY)
                minY = points[i][1];
        }
        double width = maxX - minX;
        double height = maxY - minY;
        double x = minX + width / 2.0;
        double y = minY + height / 2.0;
        return new MyRectangle2D(x, y , width, height);
    }
}




