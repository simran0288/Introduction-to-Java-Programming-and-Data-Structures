package Chapter_7;

import java.util.Scanner;

public class Exer7_10 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        double[] array = new double[10];
        for (int i = 0; i < 10; i++){
            array[i] = sc.nextDouble();
        }
        System.out.println("The minimum number's index is: "+indexOfSmallestElement(array));
    }
    public static int indexOfSmallestElement(double[] array){
        double min = array[0];
        int index = 0;
        for (int i = 1; i < array.length; i++){
            if (array[i] < min){
                min = array[i];
                index = i;}
        }
        return index;
    }
}
