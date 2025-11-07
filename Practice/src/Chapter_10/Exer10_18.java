package Chapter_10;

import java.math.BigInteger;

public class Exer10_18 {
    public static void main(String[] args) {
        BigInteger num = BigInteger.valueOf(Long.MAX_VALUE );
        num = num.add(BigInteger.ONE);
        int count = 0;
        for (int i = 0; count < 5; i++){
            if (isPrime(num)){
                System.out.println(num);
                count++;}
            num = num.add(BigInteger.ONE);
        }
    }
    public static boolean isPrime(BigInteger num){
        if (!num.equals(BigInteger.TWO) && num.mod(BigInteger.TWO).equals(BigInteger.ZERO))
            return false;
        for (BigInteger i = BigInteger.valueOf(3); i.compareTo(num.sqrt()) <= 0; i = i.add(BigInteger.ONE)){
            if (num.mod(i).equals(BigInteger.ZERO))
                return false;
        }
        return true;
    }
}
//9223372036854775837
//9223372036854775907

