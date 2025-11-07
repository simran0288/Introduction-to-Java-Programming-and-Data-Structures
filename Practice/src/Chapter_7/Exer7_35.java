package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playMore = true;
        while (playMore){
            System.out.println("Total misses: "+afterGuess());
            System.out.println("Do you want to play again? Enter y or n: ");
            char answer = sc.next().charAt(0);
            if (answer == 'n')
                playMore = false;
        }
    }

    public static String generateWord() {
        String[] words = {"program", "computer", "science", "school", "education", "amazon", "haunt",
                "vending", "machine"};
        return words[(int) (Math.random() * 9)];
    }

    public static char[] stringToCharArray(String s) {
        int length = s.length();
        char[] arr = new char[length];
        for (int i = 0; i < length; i++) {
            arr[i] = s.charAt(i);
        }
        return arr;
    }

    public static int afterGuess() {
        Scanner sc = new Scanner(System.in);
        String word = generateWord();
        int length = word.length();
        char[] wordsArray = stringToCharArray(word);
        char[] arr = new char[length];
        for (int i = 0; i < length; i++) {
            arr[i] = '*';
        }
        int miss = 0;
        while (!Arrays.equals(arr, wordsArray)) {
            System.out.print("Enter a letter in word: ");
            String output = "";
            for (int i = 0; i < length; i++) {
                output = output + arr[i];
            }
            System.out.println(output);
            char guess2 = sc.next().charAt(0);
            boolean found = false;
            for (int k = 0; k < length; k++) {
                if (wordsArray[k] == guess2) {
                    arr[k] = guess2;
                    found = true;
                }
            }
            if (!found)
                miss += 1;
        }
        return miss;
    }
}
