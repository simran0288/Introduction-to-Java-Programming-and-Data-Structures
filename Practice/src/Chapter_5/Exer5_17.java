package Chapter_5;
import java.util.Scanner;

public class Exer5_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer for the number of lines from 1 to 15: ");
        int n = sc.nextInt();
        int first;
        int i;
        for (i = 1; i <= n ; i++) {
            for (int j = 1; j <= n -1 + i; j++) {
                int space2 = n - i - j;
                if (space2 > -1)
                    System.out.print("  ");}
            first = i;
            for (int l = 1; l < 2*i; l++) {
                if (l > i - 1){
                    System.out.print(first+" ");
                    first++;}
                else {
                    System.out.print(first + " ");
                    first--;
                }

            }
            System.out.println();
        }
    }
}
