package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_15 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        int[]array = new int[10];
        for (int i = 0; i < 10; i++){
            array[i] = sc.nextInt();
        }
        sc.close();
        System.out.println("Distinct numbers are: "+ Arrays.toString(eliminateDuplicates(array)));
    }

    public static int[] eliminateDuplicates(int[] list) {
        int length = list.length;
        int countLength = length;
        int[] dupli1 = new int[length];
        int[] arrays = new int[length];
        int arrayIndex = 0;
        for (int j = 0; j < list.length; j++) {
            int index = 0;
            int number = list[j];
            for (int i = 0; i < j; i++) {
                if (arrays[i] == number){
                    index++;
                    countLength--;}
            }
            if (index == 0) {
                arrays[arrayIndex] = number;
                arrayIndex++;
            }
        }
        int[] output = new int[countLength];
        for (int k = 0; k < countLength; k++)
            output[k] = arrays[k];


        return output;
    }
}
