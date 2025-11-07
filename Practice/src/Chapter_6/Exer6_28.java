package Chapter_6;
import Chapter_6.Exer6_27;

public class Exer6_28 {
    public static void main(String[] args) {
        System.out.println("p          2^p-1");
        for (int i = 2; i <= 31; i++) {
            if (mersennePrime(i)){
                System.out.printf("%-12d %-16d%n",i,(int) (Math.pow(2, i)-1));
            }
        }
    }
    public static boolean mersennePrime(int n) {
        if (Exer6_27.isPrime((int) ((int) Math.pow(2, n)-1))){
            return true;
        }
        return false;
    }
}
