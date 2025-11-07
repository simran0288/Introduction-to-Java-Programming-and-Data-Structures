package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_2 {
    public static void main(String[] args){
        System.out.println("Enter 10 numbers.");
        Scanner sc = new Scanner(System.in);
        int[] input = new int[10];
        for (int i = 0; i <= 9; i++){
            input[i] = sc.nextInt();
        }
        sc.close();
        System.out.println("Numbers in reverse order are: "+ Arrays.toString(reverseOrder(input)));
    }
    public static int[] reverseOrder(int[] inputArray){
        int length = inputArray.length;
        int[] reversed = new int[length];
        for (int j = length-1, i = 0; j >=0 ; j--, i++){
            reversed[i] = inputArray[j];
        }
        return reversed;
    }
}
