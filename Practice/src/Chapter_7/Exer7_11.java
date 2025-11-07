package Chapter_7;

import java.util.Scanner;

public class Exer7_11 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        double[]x = new double[10];
        for (int i = 0; i <10; i++){
            x[i] = sc.nextDouble();
        }
        sc.close();
        System.out.println("The mean is: "+mean(x));
        System.out.println("The standard deviation is: "+deviation(x));
    }
    public static double mean(double[] x){
        int length = x.length;
        double sum = 0.0;
        for (int i = 0; i < length; i++){
            sum += x[i];
        }
        return (sum / length);
    }
    public static double deviation(double[] x){
        int length = x.length;
        double sum = 0.0;
        for (int i = 0; i < length; i++){
            sum += Math.pow(x[i] - mean(x), 2);
        }
        return Math.sqrt(sum / (length - 1.0));
        }
}
