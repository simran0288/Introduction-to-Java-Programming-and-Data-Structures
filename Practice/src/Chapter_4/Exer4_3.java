package Chapter_4;
public class Exer4_3 {
    public static void main(String[] args) {
        double radius = 6371.01;
        double lat1 = 35.2270869;
        double lon1 = -80.84312669999997;
        double lat2 = 32.0835407;
        double lon2 = -81.09983419999998;
        double x1 = Math.toRadians(lat1);
        double y1 = Math.toRadians(lon1);
        double x2 = Math.toRadians(lat2);
        double y2 = Math.toRadians(lon2);
        double s1 = radius * Math.acos(Math.sin (x1) * Math.sin(x2) + Math.cos(x1) * Math.cos(x2) * Math.cos(y1 - y2));
        double lat3 = 28.5383355;
        double lon3 = -81.3792364999;
        double x3 = Math.toRadians(lat3);
        double y3 = Math.toRadians(lon3);
        double s2 = radius * Math.acos(Math.sin (x2) * Math.sin(x3) + Math.cos(x2) * Math.cos(x3) * Math.cos(y2 - y3));
        double s3 = radius * Math.acos(Math.sin (x1) * Math.sin(x3) + Math.cos(x1) * Math.cos(x3) * Math.cos(y1 - y3));
        double lat4 = 33.7489954;
        double lon4 = -84.3879824;
        double x4 = Math.toRadians(lat4);
        double y4 = Math.toRadians(lon4);
        double s4 = radius * Math.acos(Math.sin (x3) * Math.sin(x4) + Math.cos(x3) * Math.cos(x4) * Math.cos(y3 - y4));
        double s5 = radius * Math.acos(Math.sin (x4) * Math.sin(x1) + Math.cos(x4) * Math.cos(x1) * Math.cos(y4 - y1));
        double s6 = radius * Math.acos(Math.sin (x2) * Math.sin(x4) + Math.cos(x2) * Math.cos(x4) * Math.cos(y2 - y4));
        double sum1 = (s1 + s5 + s6) / 2;
        double area1 = Math.sqrt(sum1 * (sum1-s1) * (sum1-s5) * (sum1-s6));
        double sum2 = (s2 + s4 + s6) / 2;
        double area2 = Math.sqrt(sum2 * (sum2-s2) * (sum2-s4) * (sum2-s6));
        double totalArea = area1 + area2;
        System.out.println(totalArea);
    }

}
