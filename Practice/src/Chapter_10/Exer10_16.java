package Chapter_10;

import java.math.BigInteger;

public class Exer10_16 {
    public static void main(String[] args) {
        BigInteger obj = new BigInteger("10000000000000000000000000000000000000000000000000");

        int count = 0;
        for (int i = 0; count < 10; i++){
            if (isDivisibleBy2Or3(obj)){
                System.out.println(obj);
                count++;

            }
            obj = obj.add(BigInteger.ONE);
        }
    }


    public static boolean isDivisibleBy2Or3(BigInteger number) {
        return number.mod(BigInteger.TWO).equals(BigInteger.ZERO) || number.mod(BigInteger.valueOf(3)).equals(BigInteger.ZERO);
    }

}
