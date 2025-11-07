package Chapter_8;

public class Exer8_12 {
    public static void main(String[] args) {
        int status  = 0;
        int income = 20000;
        System.out.println(tax(status, income));
    }
    public static double tax(int status, int income){
        double[] rates = {0.10, 0.15, 0.25, 0.28, 0.33, 0.35};
        int[][] brackets = {{8350, 33950, 82250, 171550, 372950},
                {16700, 67900, 137050, 20885, 372950},
                {8350, 33950, 68525, 104425, 186475},
                {11950, 45500, 117450, 190200, 372950} };
        double tax = 0;
        int alreadyCalculated  = 0;
        for (int j = 0; j < brackets[status].length && alreadyCalculated < income; j++){
            if (income > brackets[status][j]) {
                tax += rates[j] * (brackets[status][j] - alreadyCalculated);
                alreadyCalculated += brackets[status][j];}
            else{
                tax += rates[j] * (income - alreadyCalculated);
                alreadyCalculated += brackets[status][j];
            }
        }

        return tax;
    }

}
