package Chapter_7;

import java.util.Scanner;

public class Exer7_30 {
    public static void main(String[] args) {
        System.out.println("Enter the number of values: ");
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        System.out.println("Enter the values: ");
        int[] array = new int[length];
        for (int i = 0; i < length; i++){
            array[i] = sc.nextInt();
        }
        if (isConsecutiveFour(array))
            System.out.println("The list has four consecutive.");
        else
            System.out.println("The list has no four consecutives.");
    }
    public static boolean isConsecutiveFour(int[] values){
        for (int i = 0; i < values.length-3; i++){
            if (values[i] == values[i+1] && values[i] == values[i+2] &&
                    values[i] == values[i+3])
                return true;
        }
        return false;
    }
}