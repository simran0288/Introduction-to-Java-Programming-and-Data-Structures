package Chapter_4;
import java.util.Scanner;

public class Exer4_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the latitude and longitude of two points on the earth in degrees ");
        double lat1 = input.nextDouble();
        double lon1 = input.nextDouble();
        double lat2 = input.nextDouble();
        double lon2 = input.nextDouble();
        double radius = 6371.01;
        double x1 = Math.toRadians(lat1);
        double y1 = Math.toRadians(lon1);
        double x2 = Math.toRadians(lat2);
        double y2 = Math.toRadians(lon2);
        double d = radius * Math.acos(Math.sin (x1) * Math.sin(x2) + Math.cos(x1) * Math.cos(x2) * Math.cos(y1 - y2));
        System.out.println("The distance between the two points is " + d);
    }
}
