package Chapter_6;

public class Exer6_14 {
    public static void main(String[] args) {
        System.out.println("i           m(i)");
        for (int i = 1; i <= 901; i+=100) {
            System.out.printf("%-11d %.4f%n",i,estimatePi(i));
        }
    }
    public static double estimatePi(int number){
        double sum = 0;
        for (double i = 1.0; i <= number; i++ ){
            sum += Math.pow((-1),i+1)/(2.0*i - 1.0);
        }
        return 4.0*sum;
    }
}
