import java.util.Scanner;

public class Exer3_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer for today’s day of the week " +
                "(Sunday is 0, Monday is 1, . . . , and Saturday is 6): ");
        int day = input.nextInt();
        System.out.println("Enter the number of days after today for a future day: ");
        int daysElapsed = input.nextInt();
        int futureDayAddedToDay = daysElapsed + day;
        int remainder = futureDayAddedToDay % 7;
        String futureDay;
        switch (remainder){
            case 0:{
                futureDay = "Sunday";
                break; }
            case 1:{
                futureDay = "Monday";
                break;}
            case 2:{
                futureDay = "Tuesday";
                break;}

            case 3:{
                futureDay = "Wednesday";
                break;}
            case 4:{
                futureDay = "Thursday";
                break;}
            case 5:{
                futureDay = "Friday";
                break;}
            case 6:{
                futureDay = "Saturday";
                break;}
            default:
                futureDay = "";

        }
        System.out.println("Future day: " + futureDay);
    }
}
