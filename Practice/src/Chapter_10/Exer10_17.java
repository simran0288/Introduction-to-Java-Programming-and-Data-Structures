package Chapter_10;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Exer10_17 {
    public static void main(String[] args) {
        BigInteger max = BigInteger.valueOf(Long.MAX_VALUE);
        System.out.println(max);
        int count = 0;
        BigInteger first = squareNum(max);
        BigInteger sqrt = first.sqrt();
        System.out.println(first);
        for (int i = 1; i < 10; i++){
            BigInteger num = sqrt.add(BigInteger.valueOf(i));
            System.out.println(num.multiply(num));
        }
    }
    public static boolean sqrt(BigInteger num){
        BigInteger sqrt = num.sqrt();
        return (sqrt.multiply(sqrt).equals(num));
    }
    public static BigInteger squareNum(BigInteger num){
        if (sqrt(num))
            return num;
        BigInteger sqrt = num.sqrt();
        BigInteger squared = sqrt.multiply(sqrt);
        BigInteger min = BigInteger.valueOf(Long.MAX_VALUE);
        while (squared.compareTo(min) <= 0) {
            sqrt = sqrt.add(BigInteger.ONE);
            squared = sqrt.multiply(sqrt);}
        return squared;
    }
}
//1: 3037000500 squared = 9223372037000250000
//        2: 3037000501 squared = 9223372043074251001
//        3: 3037000502 squared = 9223372049148252004
//        4: 3037000503 squared = 9223372055222253009
//        5: 3037000504 squared = 9223372061296254016
//        6: 3037000505 squared = 9223372067370255025
//        7: 3037000506 squared = 9223372073444256036
//        8: 3037000507 squared = 9223372079518257049
//        9: 3037000508 squared = 9223372085592258064
//        10: 3037000509 squared = 9223372091666259081