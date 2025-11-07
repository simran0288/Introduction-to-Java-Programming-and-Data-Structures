package Chapter_1;

public class Exer1_12 {
    public static void main(String[] args) {
        int distanceInMiles = 24;
        double timeInSeconds = 3600 + 40 * 60 + 35;
        double distanceInKm = distanceInMiles * 1.6;
        double timeInHour = timeInSeconds / 3600;
        double speedInKmPerHour = distanceInKm / timeInHour;
        System.out.printf("Average speed in kilometers per hour: %.2f%n" ,   speedInKmPerHour);

    }
}
