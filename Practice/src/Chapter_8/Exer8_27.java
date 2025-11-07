package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_27 {
    public static void main(String[] args) {
        System.out.println("Enter a 3-by3 matrix: ");
        Scanner sc = new Scanner(System.in);
        double[][] m = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                m[i][j] = sc.nextDouble();
            }
        }
        System.out.println(Arrays.deepToString(sortColumns(m)));
    }
    public static double[][] sortColumns(double[][] copy){
        double[][] m = copy.clone();
        for (int i = 0; i < m[0].length; i++){
            double min = m[0][i];
            for (int j = 0; j < m.length; j++){
                for (int k = j+1; k < m.length; k++){
                    if (m[j][i] > m[k][i]){
                        double temp = m[k][i];
                        m[k][i] = m[j][i];
                        m[j][i] = temp;
                    }
                }
            }
        }
        return m;
    }
}
