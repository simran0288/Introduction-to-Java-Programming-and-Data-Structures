package Chapter_5;
public class Exer5_35 {
    public static void main(String[] args) {
        double sum = 0;
        for (int i = 1; i <= 624; i++){
            double num = 1.0/(Math.sqrt(i) + Math.sqrt(i+1));
            sum += num;
        }
        System.out.println("Sum = "+sum);
    }
}
