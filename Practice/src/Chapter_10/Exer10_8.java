package Chapter_10;

public class Exer10_8 {
    public static void main(String[] args) {
        System.out.println("                           2001");
        System.out.println("Taxable     Single       Married Joint     Married     Head of");
        System.out.println("Income                   or Qualifying     Separate    House hold");
        System.out.println("                         Widow(er)");
        double[] rate = {0.15, 0.275, 0.305, 0.355, 0.391};
        int[][] bracket = {{27050, 65550, 136750, 297350},
                {45200, 109250, 166500, 297350},
                {22600, 54625, 83250, 148675},
                {36250, 93650, 151650, 297350} };
        for (int i = 50000; i <= 60000; i+=1000){
            System.out.printf("%-11d", i);
            for (int j = 0; j < 4; j++){
                System.out.printf(" %-13.2f ", Tax.getTax(j, i, bracket, rate));
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();

        System.out.println("                           2009");
        System.out.println("Taxable     Single       Married Joint     Married     Head of");
        System.out.println("Income                   or Qualifying     Separate    House hold");
        System.out.println("                         Widow(er)");
        double[] rates = {0.10, 0.15, 0.25, 0.28, 0.33, 0.35};
        int[][] brackets = {{8350, 33950, 82250, 171550, 372950},
                {16700, 67900, 137050, 20885, 372950},
                {8350, 33950, 68525, 104425, 186475},
                {11950, 45500, 117450, 190200, 372950} };
        for (int i = 50000; i <= 60000; i+=1000){
            System.out.printf("%-11d", i);
            for (int j = 0; j < 4; j++){
                System.out.printf(" %-13.2f ", Tax.getTax(j, i, brackets, rates));
            }
            System.out.println();
        }
    }
}
class Tax{
    public static final int SINGLE_FILER = 0;
    public static final int MARRIED_JOINTLY_OR_QUALIFYING_WIDOWER = 1;
    public static final int MARRIED_SEPARATELY = 2;
    public static final int HEAD_OF_HOUSEHOLD = 3;
    private int filingStatus;
    private int[][] brackets;
    private double[] rates;
    private double taxableIncome;

    Tax(){
        ;
    }
    Tax(int usrFilingStatus, int[][] usrBrackets, double[] usrRates, double usrTaxableIncome){
        filingStatus = usrFilingStatus;
        brackets = usrBrackets;
        rates = usrRates;
        taxableIncome = usrTaxableIncome;
    }
    int getFilingStatus(){
        return filingStatus;
    }
    int[][] getBrackets(){
        return brackets;
    }
    double[] getRates(){
        return rates;
    }
    double getTaxableIncome(){
        return taxableIncome;
    }
    void setFilingStatus(int filingStatus){
        this.filingStatus = filingStatus;
    }
    void setBrackets(int[][] brackets){
        this.brackets = brackets;
    }
    void setRates(double[] rates){
        this.rates = rates;
    }
    void setTaxableIncome(double taxableIncome){
        this.taxableIncome = taxableIncome;
    }
    static double getTax(int status, int income, int[][] brackets, double[] rates) {
        double tax = 0;
        int[] bracket = brackets[status];

        int previousBracket = 0; // Keeps track of the last bracket processed

        for (int j = 0; j < bracket.length; j++) {
            if (income > bracket[j]) {
                tax += rates[j] * (bracket[j] - previousBracket); // Tax for this bracket
                previousBracket = bracket[j]; // Move to next bracket
            } else {
                tax += rates[j] * (income - previousBracket); // Final tax calculation
                return tax; // Stop early since we have calculated all tax
            }
        }

        // If income exceeds all brackets, apply the highest rate to the remaining amount
        tax += rates[rates.length - 1] * (income - previousBracket);

        return tax;
    }

}
