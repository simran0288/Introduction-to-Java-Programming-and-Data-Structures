package Chapter_8;

import java.util.Scanner;

public class Exer8_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-by-4 matrix row by row: ");
        double[][] array = new double[3][4];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 4; j++){
                array[i][j] = sc.nextDouble();
            }
        }
        for (int j = 0; j < 4; j++){
            System.out.println(sumColumn(array, j));
        }
    }
    public static double sumColumn(double[][] m, int columnIndex){
        int length = m.length;
        double sum = 0.0;
        for (int i = 0; i < length; i++){
            sum += m[i][columnIndex];
        }
        return sum;
    }
}
