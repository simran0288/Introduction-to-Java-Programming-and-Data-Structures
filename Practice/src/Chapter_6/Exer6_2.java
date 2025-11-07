package Chapter_6;

import java.util.Scanner;

public class Exer6_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = input.nextLong();
        System.out.println("The sum of the digits is " + sumDigits(number));
    }
    public static int sumDigits(long n){
        int length = String.valueOf(n).length();
        int sum = 0;
        for (int i = 0; i < length; i++){
            char number = String.valueOf(n).charAt(i);
            int num = Integer.parseInt(String.valueOf(number));
            sum += num;
        }
        return sum;
    }
}
