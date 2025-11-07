package Chapter_5;
public class Exer5_25 {
    public static void main(String[] args) {
        for (int j = 10000; j <= 100000; j+=10000) {
            double sum1 = 0;
            for (int i = 1; i <= j; i++) {
                double num = Math.pow(-1, i + 1) / ((2 * i) - 1.0D);
                sum1 += num;
            }
            double pi1 = 4 * sum1;
            System.out.printf("Value for pi for %6d is %f%n",j,pi1);
        }
    }
}
