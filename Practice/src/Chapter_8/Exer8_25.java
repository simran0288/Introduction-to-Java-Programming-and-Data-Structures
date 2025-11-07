package Chapter_8;

import java.util.Scanner;

public class Exer8_25 {
    public static void main(String[] args) {
        System.out.println("Enter a 3-by3 matrix: ");
        Scanner sc = new Scanner(System.in);
        double[][] m = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                m[i][j] = sc.nextDouble();
            }
        }
        System.out.println(isMarkovMatrix(m));
    }
    public static boolean isMarkovMatrix(double[][] m){
        double sum = 0.0;
        for (int i = 0; i < m[0].length; i++){
            sum = 0.0;
            for (int j = 0; j < m.length; j++){
                if (m[j][i] < 0){
                    return false;
                }
                sum += m[j][i];
            }
            if (sum != 1.0)
                return false;}
        return true;
    }
}
