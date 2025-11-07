package Chapter_6;

import java.util.Scanner;

public class Exer6_20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = input.nextLine();
        System.out.println("Number of letters in the string are: "+countLetters(s));
    }
    public static int countLetters(String s){
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                count++;
            }
        }
        return count;
    }
}
