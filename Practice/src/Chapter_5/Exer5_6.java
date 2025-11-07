package Chapter_5;
public class Exer5_6 {
    public static void main(String[] args) {
        System.out.println("Miles     Kilometers     |     Kilometers     Miles");
        int k2 = 15;
        for (int miles = 1; miles <= 10; miles++) {
            double kilometers = miles * 1.609;
            k2 += 5;
            double m2 = k2 * (12.430/20);
            System.out.printf("%-9d %-14.3f |     %-14d %-10.3f\n", miles , kilometers, k2 , m2);

        }
    }
}
