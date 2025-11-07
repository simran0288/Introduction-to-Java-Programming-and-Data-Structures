package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_31 {
    public static void main(String[] args) {
        System.out.println("Enter the number of values for list1: ");
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        System.out.println("Enter the values of list1: ");
        int[] array = new int[length];
        for (int i = 0; i < length; i++){
            array[i] = sc.nextInt();
        }
        System.out.println("Enter the number of values for list2: ");
        int length2 = sc.nextInt();
        System.out.println("Enter the values of list2: ");
        int[] array2 = new int[length2];
        for (int i = 0; i < length2; i++){
            array2[i] = sc.nextInt();
        }
        System.out.println("The merged list is: "+Arrays.toString(newSortedMerge(array, array2)));
    }
    public static int[] newSortedMerge(int[] sortedList1, int[] sortedList2){
        int[] output = new int[sortedList1.length + sortedList2.length];
        int mini = Math.min(sortedList1.length, sortedList2.length);
        int difference = Math.abs(sortedList1.length - sortedList2.length);
        int min = 0;
        if (sortedList1.length < sortedList2.length)
            min = 1;
        else
            min = 2;
        int index = 0;
        int i = 0;
        int j = 0;
        for (i = 0, j = 0; i < (sortedList2.length) && j < sortedList1.length;) {
            if (sortedList1[j] < sortedList2[i]) {
                output[index] = sortedList1[j];
                j++;
            } else if (sortedList1[j] > sortedList2[i]) {
                output[index] = sortedList2[i];
                i++;
            } else {
                if (min == 1) {
                    output[index] = sortedList1[j];
                    j++;
                } else {
                    output[index] = sortedList2[i];
                    i++;
                }
            }
            index++;
        }
        if (min == 1) {
            for (int k = i; k < sortedList2.length; k++) {
                output[index] = sortedList2[k];
                index++;
            }
        }
        else{
            for (int k = j; k < (sortedList1.length); k++) {
                output[index] = sortedList1[k];
                index++;
            }
        }

        return output;
    }
}
