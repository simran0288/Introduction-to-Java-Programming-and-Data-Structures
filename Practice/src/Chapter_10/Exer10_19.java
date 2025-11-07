package Chapter_10;

import java.math.BigInteger;

public class Exer10_19 {
    public static void main(String[] args) {
        for (int i = 2; i <= 100; i++){
            if (Exer10_18.isPrime(BigInteger.valueOf(i))){
                System.out.println(BigInteger.TWO.pow(i).subtract(BigInteger.ONE));
            }
        }
    }

    }
