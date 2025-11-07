package Chapter_10;

import java.math.BigInteger;

public class Exer10_21 {
    public static void main(String[] args) {

    BigInteger min = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
    int count = 0;
    while(count < 10){
        if ((min.mod(BigInteger.valueOf(5)).equals(BigInteger.ZERO))||(min.mod(BigInteger.valueOf(6)).equals(BigInteger.ZERO))){
            count++;
            System.out.println(min);
        }
        min = min.add(BigInteger.ONE);
    }
    }

}
