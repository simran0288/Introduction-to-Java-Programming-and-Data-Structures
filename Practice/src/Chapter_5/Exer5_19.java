package Chapter_5;
import java.util.Scanner;

public class Exer5_19 {
    public static void main(String[] args) {
        System.out.println("Enter an integer for the number of lines from 1 to 15: ");
        int n = 8;
        int first;
        int i;
        for (i = 1; i <= n; i++) {
            for (int j = 1; j <= n - 1 + i; j++) {
                int space2 = n - i - j;
                if (space2 > -1)
                    System.out.print("    ");
            }
            first = 1;
            for (int l = 1; l < 2 * i; l++) {
                if (l > i - 1) {
                    System.out.printf("%4s",first);
                    first /= 2;
                } else {
                    System.out.printf("%4s",first);
                    first *= 2;
                }
            }
            System.out.println();


        }
    }

        }
