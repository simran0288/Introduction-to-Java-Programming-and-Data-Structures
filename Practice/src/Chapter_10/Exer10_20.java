package Chapter_10;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Exer10_20 {
    public static void main(String[] args) {
        for (int l = 100; l <= 1000; l+=100){
            BigDecimal e = BigDecimal.ONE;
            for (int i = 1; i <= l; i ++) {
            BigDecimal factorial = BigDecimal.ONE;
            for (int j = 1; j <= i; j++) {
                factorial = factorial.multiply(BigDecimal.valueOf(j));
            }
            BigDecimal num = BigDecimal.ONE.divide(factorial, 25, RoundingMode.HALF_UP);
            e = e.add(num);
        }
        System.out.println(l+" " +e);}

//        double e = 1;
//        for (int i = 1; i <= 20; i++) {
//            int factorial = 1;
//            for (int j = 1; j <= i; j++) {
//                factorial *= j;
//            }
//            double num = 1.0 / factorial;
//            e += num;
//            System.out.printf("Value of e of %2d is %.16f%n", i, e);

    }
}
