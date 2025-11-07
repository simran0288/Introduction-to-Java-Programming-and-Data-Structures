import java.util.Scanner;

public class Exer3_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a temperature between -58°F and 41°F and a " +
                "wind speed greater than or equal to 2 mph");
        double t = sc.nextDouble();
        if (t < -58 || t > 41) {
            System.out.println("Invalid temperature");
            System.exit(0);
        }
        double v = sc.nextDouble();
        if (v < 2){
            System.out.println("Invalid wind speed");
            System.exit(0);}
        double windChill = 35.74 + 0.6215 * t - 35.75 * Math.pow(v, 0.16) + 0.4275 * t * Math.pow(v, 0.16);
        System.out.printf("The wind chill is %.3f" , windChill);
    }
}
