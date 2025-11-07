package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_14 {
    public static void main(String[] args) {
        System.out.println("Enter 5 numbers: ");
        Scanner sc = new Scanner(System.in);
        int[]array = new int[5];
        for (int i = 0; i < 5; i++){
            array[i] = sc.nextInt();
        }
        sc.close();
        System.out.println("GCD is: "+gcd(array));
    }
    public static int gcd(int... numbers){
        int length = numbers.length;
        Arrays.sort(numbers);
        int smallest = numbers[0];
        int i = smallest;
        for (i = smallest; i >= 1; i-- ){
            boolean divides = true;
            for (int j = 0; j < length && divides; j++){
                if (numbers[j] % i != 0){
                    divides = false;
                }
            }
            if (divides)
                return i;
        }
        return 0;
    }
}
