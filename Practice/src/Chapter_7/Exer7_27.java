package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_27 {
    public static void main(String[] args) {
        System.out.println("Enter list1 size and contents: ");
        Scanner sc = new Scanner(System.in);
        int length1 = sc.nextInt();
        int[] list1 = new int[length1];
        for (int i = 0; i < length1; i++){
            list1[i] = sc.nextInt();
        }
        System.out.println("Enter list2 size and contents: ");
        int length2 = sc.nextInt();
        int[] list2 = new int[length1];
        for (int i = 0; i < length2; i++){
            list2[i] = sc.nextInt();
        }
        if (equals(list1, list2))
            System.out.println("The two lists are identical.");
        else
            System.out.println("The two lists are not identical.");
    }
    public static boolean equals(int[] list1, int[] list2){
        if (list1.length != list2.length)
            return false;
        Arrays.sort(list1);
        Arrays.sort(list2);
        for (int i = 0; i < list1.length; i++){
            if (list1[i] != list2[i])
                return false;
        }
        return true;
    }
}
