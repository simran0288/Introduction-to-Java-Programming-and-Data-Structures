package Chapter_7;

import java.util.Arrays;

public class Exer7_6 {
    public static void main(String[] args){
        int count = 0;
        int i = 2;
        while (count < 50){
            if (isPrime(i)){
                System.out.print(i+" ");
                count++;
            }
            i++;
        }
    }
    public static boolean isPrime(int n){
        int[] primes = new int[50];
        int index = 0;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            boolean checker = true;
            for (int j = 2; j <= Math.sqrt(i) && checker; j++) {
                if (i % j == 0)
                    checker = false;
            }
            if (checker){
                primes[index] = i;
                index++;
            }
        }
        for (int i = 0; i < index; i++){
            if (n % primes[i] == 0)
                return false;
        }
        return true;
    }
}
