package Chapter_5;
public class Exer5_26 {
    public static void main(String[] args) {
        double e = 1;
        for (int i = 1; i <= 20; i++) {
            int factorial = 1;
            for (int j = 1; j <= i; j++) {
                factorial *= j;
            }
            double num = 1.0 / factorial;
            e += num;
            System.out.printf("Value of e of %2d is %.16f%n", i, e);
        }
    }
}
