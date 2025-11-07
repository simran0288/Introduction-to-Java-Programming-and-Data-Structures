package Chapter_8;

import java.util.Scanner;

public class Exer8_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 4-by-4 matrix row by row: ");
        double[][] array = new double[4][4];
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++)
                array[i][j] = sc.nextDouble();
        }
        System.out.println("Sum of the elements in the major diagonal is: "+sumMajorDiagonal(array));
    }
    public static double sumMajorDiagonal(double[][] m){
        int length = m.length;
        double sum = 0.0;
        for (int i = 0; i < length; i++){
            sum += m[i][i];
        }
        return sum;
    }
}
