package Chapter_2;

import java.util.Scanner;

public class Exer2_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter initial velocity in meters per second");
        float initialVelocity = sc.nextFloat();
        System.out.println("Please enter ending velocity in meters per second");
        float finalVelocity = sc.nextFloat();
        System.out.println("Please enter the time span in seconds");
        float timeSpan = sc.nextFloat();
        float acceleration = (finalVelocity - initialVelocity) / timeSpan;
        System.out.println("Acceleration: " + acceleration);
    }
}
