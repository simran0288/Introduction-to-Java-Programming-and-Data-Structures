package Chapter_5;
public class Exer5_5 {
    public static void main(String[] args) {
        System.out.println("Kilograms     Pounds          |     Pounds     Kilograms");
        int k2 = 15;
        for (int miles = 1; miles <= 199; miles++) {
            double kilometers = miles * 2.2;
            k2 += 5;
            double m2 = k2 * (9.09/20);
            System.out.printf("%-14d %-14.1f |     %-14d %-10.2f\n", miles , kilometers, k2 , m2);
            miles++;

        }
    }
}
