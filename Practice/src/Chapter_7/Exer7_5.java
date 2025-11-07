package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_5 {
    public static void main(String[] args){
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        int[] arrays = new int[10];
        int arrayIndex = 0;
        for (int j = 0; j < 10; j++) {
            int index = 0;
            int number = sc.nextInt();
            for (int i = 0; i < j; i++) {
                if (arrays[i] == number)
                    index++;
            }
            if (index == 0) {
                arrays[arrayIndex] = number;
                arrayIndex++;
            }
        }
        System.out.println("The number of distinct numbers is: "+arrayIndex);
        System.out.print("The distinct numbers are: ");
        for (int l = 0; l < arrayIndex;l++)
            System.out.print(arrays[l]+" ");
    }
}
