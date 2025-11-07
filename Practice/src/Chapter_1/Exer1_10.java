package Chapter_1;

public class Exer1_10 {
    public static void main(String[] args) {
        double distanceInKm = 14;
        double timeInHour = 45.5 / 60;
        double distanceInMiles = distanceInKm / 1.6;
        double speedInMilesPerHour = distanceInMiles / timeInHour;
        System.out.printf("Speed in miles per hour = %.2f%n" , speedInMilesPerHour);
    }
}
