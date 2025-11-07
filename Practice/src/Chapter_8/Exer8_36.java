package Chapter_8;

import java.awt.desktop.OpenURIEvent;
import java.util.Arrays;
import java.util.Scanner;

public class Exer8_36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = 4;
        char[][] m = new char[length][length];
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length; j++){
                m[i][j] = sc.next().charAt(0);
            }
        }
        System.out.println(latinSquareInRow(m) && latinSquareInColumn(m));
        if (!(latinSquareInRow(m) && latinSquareInColumn(m)))
            System.out.println(Arrays.toString(eligibleLetters(4)));

    }
    public static char[] eligibleLetters(int length){
        char[] letters = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
        char[] output = new char[length];
        for (int i = 0; i < length; i++){
            output[i] = letters[i];
        }
        return output;
    }
    public static boolean latinSquareInRow(char[][] x){
        int length = x.length;
        char[] letters = eligibleLetters(length);
        for (int i = 0; i < length; i++){
            boolean found = false;
            for (int k = 0; k < length; k++){
                for (int j = 0; j < length; j++){
                    if (x[k][j] == letters[i])
                        found = true;

                }
                if (!found)
                    return false;
            }

        }
        return true;
    }
    public static boolean latinSquareInColumn(char[][] x){
        int length = x.length;
        char[] letters = eligibleLetters(length);
        for (int i = 0; i < length; i++) {
            boolean found = false;
            for (int k = 0; k < length; k++) {
                for (int j = 0; j < length; j++) {
                    if (x[j][k] == letters[i])
                        found = true;

                }
                if (!found)
                    return false;
            }
        }
        return true;
    }
}
