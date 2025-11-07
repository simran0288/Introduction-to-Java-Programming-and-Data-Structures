package Chapter_6;

public class Exer6_9 {
    public static void main(String[] args) {
        System.out.println("Feet        Meters         |     Meters          Feet   ");
        System.out.println("-------------------------------------------------------");
        for (double i = 1.0, j = 20.0; i <= 10.0 && j <= 65.0 ;i++,j+=5 ){
            System.out.printf("%-12.1f %-10.3f     |     %-10.1f     %-7.3f%n", i, footToMeter(i), j , meterToFoot(j));
        }
    }
    public static double footToMeter(double foot){
        return 0.305 * foot;
    }
    public static double meterToFoot(double meter){
        return 3.279 * meter;
    }
}
