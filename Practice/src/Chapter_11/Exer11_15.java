package Chapter_11;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_15 {
    public static void main(String[] args) {
        System.out.println("Enter the number of points: ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        ArrayList<double[]> array = new ArrayList<>();
        for (int i = 0; i < size; i++){
            double[] sub = new double[2];
            for (int j = 0; j < 2; j++){
                sub[j] = sc.nextDouble();
            }
            array.add(sub);
        }
        System.out.println(area(array));
    }

    public static double area(ArrayList<double[]> points){
        int size = points.size();
        double sum1 = 0;
        double sum2 = 0;
        for (int i = 0; i < size; i++){
            if (i < size - 1) {
                sum1 += points.get(i)[0] * points.get(i + 1)[1];
                sum2 += points.get(i)[1] * points.get(i + 1)[0];
            }
            else if ( i == size - 1){
                sum1 += points.get(i)[0] * points.get(0)[1];
                sum2 += points.get(i)[1] * points.get(0)[0];
            }
        }
        double area = (1/2.0) * (sum1 - sum2);
        if (area < 0)
            return -1 * area;
        return area;
    }
}
//-12 0 -8.5 10 0 11.4 5.5 7.8 6 -5.5 0 -7 -3.5 -5.5