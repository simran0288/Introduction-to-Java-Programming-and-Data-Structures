package Chapter_5;
public class Exer5_3 {
    public static void main(String[] args) {
        System.out.println("Kilograms          Pounds");
        for (int i = 1; i <= 199; i++) {
            int kgs = i;
            double pounds = kgs * 2.2;
            System.out.printf("%-19d %.1f\n", kgs, pounds);
            i++;

        }
    }
}
