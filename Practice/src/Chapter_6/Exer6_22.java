package Chapter_6;

import java.util.Scanner;

public class Exer6_22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer value: ");
        int a = input.nextInt();
        System.out.println("Square root of "+a+" is: "+sqrt(a));
    }
    public static double sqrt(long n){
        double lastGuess = 0.01;
        double nextGuess = (lastGuess + n / lastGuess) / 2;
        while (Math.abs(nextGuess - lastGuess) > 0.0001){
            lastGuess = nextGuess;
            nextGuess = (lastGuess + n / lastGuess) / 2;
        }
        return nextGuess;
    }
}
