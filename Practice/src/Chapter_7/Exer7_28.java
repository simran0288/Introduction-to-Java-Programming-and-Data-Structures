package Chapter_7;

import java.util.Scanner;

public class Exer7_28 {
    public static void main(String[] args) {
        System.out.println("Enter 10 numbers: ");
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++){
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < 10; i++){
            for (int j = i; j < 10; j++){
            System.out.println(arr[i]+ " "+arr[j]);
        }
    }

}}
