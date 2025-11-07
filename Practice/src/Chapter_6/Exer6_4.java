package Chapter_6;

import java.util.Scanner;

public class Exer6_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        System.out.print(number+" in reversed order: ");
        reverse(number);

    }
    public static void reverse(int number){
        String str = String.valueOf(number);
        String reversed = "";
        for (int i = str.length()-1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        System.out.println(Integer.parseInt(reversed));
    }
}
