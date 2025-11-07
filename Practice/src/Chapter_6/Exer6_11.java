package Chapter_6;

public class Exer6_11 {
    public static void main(String[] args) {
        System.out.println("Sales Amount     Commission");
        for (int i = 10000; i <= 100000; i+=5000) {
            System.out.printf("%-17d %.1f%n", i, computeCommission(i));
        }
    }
    public static double computeCommission(double salesAmount){
        double firstBracketRate = 0.08;
        double secondBracketRate = 0.1;
        double thirdBracketRate = 0.12;
        double sum = 0;
        if (salesAmount <= 5000)
                sum = salesAmount*firstBracketRate;
        else if (salesAmount <= 10000)
                sum = (firstBracketRate * 5000) + ((salesAmount- 5000)*secondBracketRate);
        else
                sum = (firstBracketRate * 5000) + (5000*secondBracketRate) +
                        ((salesAmount-10000)*thirdBracketRate);
        return sum;

    }
}
