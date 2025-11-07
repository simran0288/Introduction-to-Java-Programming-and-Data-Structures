package Chapter_6;

import java.util.Scanner;

public class Exer6_21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = input.nextLine();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)){
                System.out.print(getNumber(ch));
            }
            else
                System.out.print(ch);
        }
    }
    public static int getNumber(char uppercaseLetter) {
        char copy = Character.toLowerCase(uppercaseLetter);
        int number = 0;
        if (copy >= 'a' && copy <= 'z') {
            if (copy <= 'c')
                number = 2;
            else if (copy <= 'f')
                number = 3;
            else if (copy <= 'i')
                number = 4;
            else if (copy <= 'l')
                number = 5;
            else if (copy <= 'o')
                number = 6;
            else if (copy <= 's')
                number = 7;
            else if (copy <= 'v')
                number = 8;
            else if (copy <= 'z')
                number = 9;
        }
        return number;
    }
}
