package Chapter_5;
import java.util.Scanner;

public class Exer5_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer, the input ends if it is 0: ");
        double a = sc.nextDouble();
        if (a != 0) {
        int positive = 0;
        int negative = 0;
        double total = 0;
        while (a != 0){
            if (a > 0)
                positive++;
            if (a < 0)
                negative++;
            total += a;
            a = sc.nextDouble();
        }
        System.out.println("The number of positives is: " + positive);
        System.out.println("The number of negatives is: " + negative);
        System.out.println("The total is: " + total);
        System.out.printf("The average is: %.3f" , total/(positive + negative));}
        else
            System.out.println("No numbers are entered except 0.");
    }
}
