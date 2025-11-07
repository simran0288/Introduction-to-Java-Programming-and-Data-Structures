package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_26 {
    public static void main(String[] args) {
        System.out.println("Enter a 3-by3 matrix: ");
        Scanner sc = new Scanner(System.in);
        double[][] m = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                m[i][j] = sc.nextDouble();
            }
        }
        System.out.println(Arrays.deepToString(sortRows(m)));
    }
    public static double[][] sortRows(double[][] copy){
        double[][] m = copy.clone();
        for (int i = 0; i < m.length; i++){
            double min = m[i][0];
            for (int j = 0; j < m[i].length; j++){
                for (int k = j+1; k < m[i].length; k++){
                    if (m[i][j] > m[i][k]){
                         double temp = m[i][k];
                         m[i][k] = m[i][j];
                         m[i][j] = temp;
                    }
                }
            }
        }
        return m;
    }
}
