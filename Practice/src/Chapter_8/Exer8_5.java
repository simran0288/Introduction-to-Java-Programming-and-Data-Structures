package Chapter_8;

import java.util.Arrays;
import java.util.Scanner;

public class Exer8_5 {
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
        double[][] output = addMatrix(array, array2);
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
    public static double[][] addMatrix(double[][] a, double[][] b){
        double[][] c = new double[a.length][a[1].length];
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[1].length; j++){
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        return c;
    }
}
