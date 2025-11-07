package Chapter_6;

import java.util.Scanner;

public class Exer6_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        printMatrix(number);
    }
    public static void printMatrix(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                int num = (int) (Math.random() * 2);
                System.out.print(num + "  ");
            }
            System.out.println();
        }
    }
}
