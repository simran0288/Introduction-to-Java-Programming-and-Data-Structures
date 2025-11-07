package Chapter_6;

import java.util.Scanner;

public class Exer6_23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = input.nextLine();
        System.out.print("Enter a character: ");
        char c = input.next().charAt(0);
        System.out.println(c+ " occured "+count(s, c)+" times in the string "+"\""+s+"\"");
    }
    public static int count(String str, char a){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                count++;
            }

        }
        return count;
    }
}
