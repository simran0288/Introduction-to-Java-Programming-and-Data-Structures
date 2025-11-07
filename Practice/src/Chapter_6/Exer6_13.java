package Chapter_6;

public class Exer6_13 {
    public static void main(String[] args) {
        System.out.println("i           m(i)");
        for (int i = 1; i <= 20; i++) {
            System.out.printf("%-11d %.4f%n",i,sumSeries(i));
        }
    }
    public static double sumSeries(int number){
        double sum = 0;
        for (double i = 1.0; i <= number; i++ ){
            sum += i / (i+1.0);
        }
        return sum;
    }
}
