package Chapter_5;
public class Exer5_39 {
    public static void main(String[] args) {
        double basePay = 5000;
        double firstBracketRate = 0.08;
        double secondBracketRate = 0.1;
        double thirdBracketRate = 0.12;
        double sum = basePay;
        double total = 0.01;
        while (sum < 30000){
            if (total <= 5000)
                sum = basePay + total*firstBracketRate;
            else if (total <= 10000)
                sum = basePay + (firstBracketRate * 5000) + ((total- 5000)*secondBracketRate);
            else
                sum = basePay + (firstBracketRate * 5000) + (5000*secondBracketRate) +
                        ((total-10000)*thirdBracketRate);
            total += 0.01;
        }
        System.out.println(total);
    }
}
