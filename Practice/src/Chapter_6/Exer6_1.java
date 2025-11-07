package Chapter_6;

import java.util.Scanner;

public class Exer6_1 {
    public static void main(String[] args) {
        int length  = 0;
        for (int i = 1; i  <= 100; i++){
            if (length < 10){
                System.out.printf("%7d",getPentagonalNumber(i));
                length++;
            }
            else{
                System.out.printf("\n%7d" , getPentagonalNumber(i));
                length = 1;
            }
        }
    }

    public static int getPentagonalNumber(int n) {
        int pentagonal = n*(3 * n - 1) / 2;
        return pentagonal;
    }

}
