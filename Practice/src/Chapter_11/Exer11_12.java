package Chapter_11;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer11_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> array = new ArrayList<>();
        for (int i = 0; i < 5; i++){
            array.add(sc.nextDouble());
        }
        System.out.println(sum(array));
    }
    public static double sum(ArrayList<Double> list){
        double sum = 0;
        for (Double num: list){
            sum += num;
        }
        return sum;
    }
}
