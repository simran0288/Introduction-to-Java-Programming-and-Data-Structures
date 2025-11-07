package Chapter_13;

import java.math.BigInteger;

public class Exer13_18 {
    public static void main(String[] args) {
        Rational2 sum = new Rational2();
        for (BigInteger i = BigInteger.ONE; i.compareTo(BigInteger.valueOf(100)) < 0; i = i.add(BigInteger.ONE)){
            Rational2 r1 = new Rational2(i, i.add(BigInteger.ONE) );
            sum = sum.add(r1);
        }
        System.out.println(sum);

    }
}
