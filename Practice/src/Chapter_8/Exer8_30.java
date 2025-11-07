package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_30 {
    public static void main(String[] args) {
        System.out.println("Enter values of a00, a01, a10, a11, b0, and b1: ");
        Scanner sc = new Scanner(System.in);
        double[][] a = new double[2][2];
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++)
                a[i][j] = sc.nextDouble();
        }
        double[] b = new double[2];
        for (int i = 0; i < 2; i++){
            b[i] = sc.nextDouble();
        }
        sc.close();
        System.out.println("Solution to the equations is "+ Arrays.toString(linearEquation(a,b)));
    }
    public static double[] linearEquation(double[][] a, double[] b){
        if ((a[0][0]*a[1][1] - a[0][1]*a[1][0]) == 0)
            return null;
        double[] sol = new double[2];
        double x = (b[0]*a[1][1] - b[1]*a[0][1]) / (a[0][0]*a[1][1] - a[0][1]*a[1][0]);
        double y = (b[1]*a[0][0] - b[0]*a[1][0]) / (a[0][0]*a[1][1] - a[0][1]*a[1][0]);
        sol[0] = x;
        sol[1] = y;
        return sol;
    }
}
