package Chapter_8;

import java.util.Scanner;

public class Exer8_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-by-3 matrix row by row: ");
        double[][] array = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++)
                array[i][j] = sc.nextDouble();
        }
        System.out.println("Enter another 3-by-3 matrix: ");
        double[][] array2 = new double[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++)
                array2[i][j] = sc.nextDouble();
        }
        double[][] output = multiplyMatrix(array, array2);
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.print("    ");for (int j = 0; j < 3; j++){
                System.out.print(array2[i][j]+" ");}
            System.out.print("    ");
            for (int j = 0; j < 3; j++){
                System.out.print(output[i][j]+" ");}
            System.out.println();}
    }
    public static double[][] multiplyMatrix(double[][] a, double[][] b){
        double[][] output = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int k = 0; k < b[0].length; k++) {
                double sum = 0;
                int j = 0;
                for (j = 0; j < b.length; j++) {
                    sum += a[i][j] * b[j][k];
                }
                output[i][k] = sum;
            }
        }
        return output;
    }
}
