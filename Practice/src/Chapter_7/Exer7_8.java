package Chapter_7;

import java.util.Scanner;

public class Exer7_8 {
    public static void main(String[] args) {
        System.out.println("Enter 10 integers: ");
        Scanner sc = new Scanner(System.in);
        int[] array1 = new int[10];
        for (int i = 0; i <= 9; i++){
            int number = sc.nextInt();
            array1[i] = number;
        }
        System.out.println("The average is: "+average(array1));
        System.out.println("Enter 10 floating point numbers: ");
        double[] array2 = new double[10];
        for (int i = 0; i <= 9; i++){
            double number2 = sc.nextDouble();
            array2[i] = number2;
        }
        sc.close();
        System.out.println("The average is: "+average(array2));
    }
    public static double average(int[] array){
        double sum = 0.0;
        for (int i = 0; i < array.length; i++){
            sum += array[i];
        }
        return (sum/array.length);
    }

    public static double average(double[] array){
        double sum = 0.0;
        for (int i = 0; i < array.length; i++){
            sum += array[i];
        }
        return (sum/array.length);
    }
}
