package Chapter_8;

public class Exer8_15 {
    public static void main(String[] args) {
        double[][] points = {{3.4, 2}, {6.5, 9.5}, {2.3, 2.3}, {5.5, 5}, {-5, 4}};
        double[][] points2 = {{1, 1}, {2, 2}, {3, 3}, {5, 5}, {4, 4}};
        if (sameLine(points)) {
            System.out.println("Yes");
        }
        if (sameLine(points2))
            System.out.println("Yes all points are on same line.");
    }

    public static boolean sameLine(double[][] points) {
        for (int i = 0; i < points.length - 2; i++) {
                double x0 = points[i][0];
                double y0 = points[i][1];
                double x1 = points[i + 1][0];
                double y1 = points[i + 1][1];
                double x2 = points[i + 2][0];
                double y2 = points[i + 2][1];
                double decider = (x1 - x0) * (y2 - y0) - (x2 - x0) * (y1 - y0);
                if (decider != 0)
                    return false;
        }
        return true;
    }
}
