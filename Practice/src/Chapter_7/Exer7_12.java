package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_12 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        double[] x = new double[10];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 10; i++){
            x[i] = sc.nextDouble();
        }
        sc.close();
        System.out.println("Numbers in reversed order are: ");
        System.out.println(Arrays.toString(reverseArray(x)));
    }
    public static double[] reverseArray(double[] x){
        int length = x.length;
        double[] reverse = new double[length];
        for (int i = length - 1, j = 0; i >= 0; i--, j++){
            reverse[j] = x[i];
        }
        return reverse;
    }
}
