package Chapter_1;

public class Exer1_13 {
    public static void main(String[] args) {
        float a = 3.4F;
        float b = 50.2F;
        float c = 2.1F;
        float d = 0.55F;
        float e = 44.5F;
        float f = 5.9F;
        float x = (d * e - b * f) / (a * d - b * c);
        float y = (a * f - c * e) / (a * d - b * c);
        System.out.printf("x = %.2f%n", x);
        System.out.printf("y = %.2f%n", y);
    }
}
