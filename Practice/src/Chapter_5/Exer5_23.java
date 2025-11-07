package Chapter_5;
public class Exer5_23 {
    public static void main(String[] args) {
        double sum = 0;
        for (int i = 1; i <= 50000; i++) {
            double num = 1.0 / i;
            sum += num;
        }
        System.out.println("Summation result from left to right =  "+sum);
        double sum2 = 0;
        for (int i = 50000; i >= 1; i--) {
            double num2 = 1.0 / i;
            sum2 += num2;
        }
        System.out.println("Summation result from right to left =  "+sum2);
        System.out.println("Difference between left and right = "+Math.abs(sum2 - sum));
    }
}
