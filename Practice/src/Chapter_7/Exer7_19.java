package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_19 {
    public static void main(String[] args){
        System.out.println("Enter the size of the list: ");
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int[] array = new int[length];
        System.out.println("Enter the contents of the list: ");
        for (int i = 0; i < length; i++)
            array[i] = sc.nextInt();
        sc.close();
        if (isSorted(array))
            System.out.println("The list is already sorted.");
        else
            System.out.println("The list is not sorted.");
    }
    public static boolean isSorted(int[] list){
        int[] copy = list.clone();
        Arrays.sort(copy);
        for (int i = 0; i < list.length; i++){
            if (list[i] != copy[i])
                return false;}
        return true;
    }
}
