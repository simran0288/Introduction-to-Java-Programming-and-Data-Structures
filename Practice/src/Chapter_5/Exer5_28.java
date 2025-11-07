package Chapter_5;
import java.util.Scanner;

public class Exer5_28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the year: ");
        int year = sc.nextInt();
        System.out.println("Please enter an integer first day of the year " +
                "for example 1 for monday, 2 for tuesday etc, :");
        int day = sc.nextInt();
        int firstDay = day;
        String month ="";
        int nextDay = day;
        int days;
        String dayOfTheWeek = "";
        for (int i = 1; i <= 12 ; i++){
            if (i == 1){
                month = "January";
                nextDay += 31;
                firstDay = day;}
            if (i == 2) {
                month = "February";
                firstDay += 31;

                if ((year % 4 == 0 || year % 400 == 0) && (year % 100 != 0)) {
                    nextDay += 29;
                } else
                    nextDay += 28;}
            if (i == 3){
                    month = "March";
                    firstDay = nextDay;
                    nextDay += 31;}
                if (i == 4){
                    month = "April";
                    firstDay = nextDay;
                    nextDay += 30;
                }

                if (i == 5){
                    month = "May";
                    firstDay = nextDay;
                    nextDay += 31;}
                if (i == 6){
                    month = "June";
                    firstDay = nextDay;
                    nextDay += 30;}
                if (i == 7){
                    month = "July";
                    firstDay = nextDay;
                    nextDay  += 31;}
                if (i == 8){
                    month = "August";
                    firstDay = nextDay;
                    nextDay += 31;}
                if (i == 9){
                    month = "September";
                    firstDay =nextDay;
                    nextDay += 30;}
                if (i == 10){
                    month = "October";
                    firstDay = nextDay;
                    nextDay += 31;}
                if (i == 11){
                    month = "November";
                    firstDay = nextDay ;
                    nextDay+= 30;}
                if (i == 12){
                    month = "December";
                    firstDay = nextDay;}
                int checker = firstDay % 7;
                if (checker == 1)
                    dayOfTheWeek = "Monday";
                else if (checker == 2)
                    dayOfTheWeek = "Tuesday";
                else if (checker == 3)
                    dayOfTheWeek = "Wednesday";
                else if (checker == 4)
                    dayOfTheWeek = "Thursday";
                else if (checker == 5)
                    dayOfTheWeek = "Friday";
                else if (checker == 6)
                    dayOfTheWeek = "Saturday";
                else if (checker == 0)
                    dayOfTheWeek = "Sunday";
            System.out.println(month + " 1, "+ year+" is "+dayOfTheWeek);
        }
    }
}
