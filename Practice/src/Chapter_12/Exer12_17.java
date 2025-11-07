package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Exer12_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file name");
        String fileName = sc.next();
        ArrayList<String> arrayOfWords = new ArrayList<>();
        String word = "";
        try {
            Scanner reader = new Scanner(new File(fileName));
            while (reader.hasNext()) {
                arrayOfWords.add(reader.next());

            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found...");
            System.exit(0);
        }
            boolean playMore = true;
            while (playMore) {
                word = arrayOfWords.get((int) (Math.random() * arrayOfWords.size()));
                System.out.println("Total misses: " + afterGuess(word));
                System.out.println("Do you want to play again? Enter y or n: ");
                char answer = sc.next().charAt(0);
                if (answer == 'n')
                    playMore = false;
            }

    }

    public static String generateWord(ArrayList<String> arrayOfWords) {
        try {
            return arrayOfWords.get((int) (Math.random() * arrayOfWords.size()));
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());}
        return "";
    }

    public static char[] stringToCharArray(String s) {
        int length = s.length();
        char[] arr = new char[length];
        for (int i = 0; i < length; i++) {
            arr[i] = s.charAt(i);
        }
        return arr;
    }

    public static int afterGuess(String word) {
        Scanner sc = new Scanner(System.in);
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
