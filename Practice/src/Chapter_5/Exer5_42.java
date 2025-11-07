package Chapter_5;
import java.util.Scanner;

public class Exer5_42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your target salary of year: ");
        double target = sc.nextDouble();
        double basePay = 5000;
        double firstBracketRate = 0.08;
        double secondBracketRate = 0.1;
        double thirdBracketRate = 0.12;
        double sum = basePay;
        double total = 0.01;
        for (total = 0.01; sum < target; total += 0.01){
            if (total <= 5000)
                sum = basePay + total*firstBracketRate;
            else if (total <= 10000)
                sum = basePay + (firstBracketRate * 5000) + ((total- 5000)*secondBracketRate);
            else
                sum = basePay + (firstBracketRate * 5000) + (5000*secondBracketRate) +
                        ((total-10000)*thirdBracketRate);
        }
        System.out.println(total);
    }
}
