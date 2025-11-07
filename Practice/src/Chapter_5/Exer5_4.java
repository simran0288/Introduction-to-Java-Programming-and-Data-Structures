package Chapter_5;
public class Exer5_4 {
    public static void main(String[] args) {
        System.out.println("Miles    Kilometers");
        for (int miles = 1; miles <= 10; miles++) {
            double kilometers = miles * 1.609;
            System.out.printf("%-8d %.3f%n", miles, kilometers);
        }
    }
}
