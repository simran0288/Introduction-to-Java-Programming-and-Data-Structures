package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_20 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        double[]array = new double[10];
        for (int i = 0; i < 10; i++){
            array[i] = sc.nextDouble();
        }
        sc.close();
        System.out.println("Sorted list: "+ Arrays.toString(sorted(array)));
    }
    public static double[] sorted(double[] array){
        for (int i = 0; i < array.length; i++){
            for (int j = i+1; j < array.length; j++){
                if (array[i] > array[j]){
                    double temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        return array;
    }
}
