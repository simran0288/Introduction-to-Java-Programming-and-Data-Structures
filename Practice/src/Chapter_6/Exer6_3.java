package Chapter_6;

import java.util.Scanner;

public class Exer6_3 {
    public static void main(String[] args) {
        System.out.println("Enter an integer: ");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (isPalindrome(number)) {
            System.out.println(number + " is a palindrome.");
        }
        else {
            System.out.println(number + " is not a palindrome.");
        }
    }
    public static boolean isPalindrome(int number){
        int reversed = reverse(number);
        if(reversed == number){
            return true;
        }
        return false;

    }
    public static int reverse(int number){
        String str = String.valueOf(number);
        String reversed = "";
        for (int i = str.length()-1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        return Integer.parseInt(reversed);
    }
}
