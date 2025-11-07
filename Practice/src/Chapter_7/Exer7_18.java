package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_18 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        double[]array = new double[10];
        for (int i = 0; i < 10; i++){
            array[i] = sc.nextDouble();
        }
        sc.close();
        System.out.println("Distinct numbers are: "+ Arrays.toString(bubbleSort(array)));
    }
    public static double[] bubbleSort(double[] x){
        int length = x.length;
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length-1; j++){
                if (x[j] > x[j+1]) {
                    double temp = x[j+1];
                    x[j+1] = x[j];
                    x[j] = temp;
                }

            }
        }
        return x;
    }
}
