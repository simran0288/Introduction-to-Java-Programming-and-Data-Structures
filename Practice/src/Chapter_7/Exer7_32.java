package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_32 {
    public static void main(String[] args) {
        System.out.println("Enter the list size: ");
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int[] arr = new int[length];
        System.out.println("Enter the elements: ");
        for (int i = 0; i < length; i++){
            arr[i] = sc.nextInt();
        }
        partition(arr);
    }
    public static int partition(int[] list){
        int pivot = list[0];
        int length = list.length;
        int[] output = new int[length];
        int index = 0;
        int j = 1;
        for (int i = 1; i < length; i++){
            if (list[i] <= pivot){
                output[index] = list[i];
                index++;
            }
            else if(list[i] > pivot){
                output[length - j] = list[i];
                j++;
            }
        }
        output[index] = pivot;
        System.out.println("After the partition, the list is: "+ Arrays.toString(output));
        return index;
    }
}
