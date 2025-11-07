package Chapter_6;
import Chapter_6.Exer6_27;

public class Exer6_29 {
    public static void main(String[] args) {
        for (int i = 2; i < 1000; i++) {
            if (twinPrime(i)) {
                System.out.println("("+i+", "+(i+2)+")");
            }
        }
    }
    public static boolean twinPrime(int n) {
        if (Exer6_27.isPrime(n)) {
            if (Exer6_27.isPrime(n + 2)) {
                return true;
            }
        }
        return false;
    }


}
