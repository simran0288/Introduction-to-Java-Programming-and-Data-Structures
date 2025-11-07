package Chapter_5;
public class Exer5_7 {
    public static void main(String[] args) {
        double currentFees = 10000;
        double increasePercent = 0.05;
        double newFees = currentFees;
        for (int i = 1; i <= 10; i++) {
            newFees += newFees * increasePercent;
        }
        System.out.printf("Tuition fees after 10 years will be $%8.3f%n", newFees);
        double sum = 0;
        for (int i = 1; i <= 4; i++) {
            newFees += newFees * increasePercent;
            sum += newFees;
        }
        double output = sum ;
        System.out.printf("Fees for 4 years after 10 years: $%8.3f", output );
    }
}
