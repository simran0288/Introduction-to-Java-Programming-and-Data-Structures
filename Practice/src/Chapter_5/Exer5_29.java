package Chapter_5;
import java.util.Scanner;
public class Exer5_29 {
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
        int monthDays = 0;
        String dayOfTheWeek = "";
        for (int i = 1; i <= 12 ; i++){
            if (i == 1){
                monthDays = 31;
                month = "January";
                nextDay += 31;
                firstDay = day;}
            if (i == 2) {
                month = "February";
                firstDay += 31;

                if ((year % 4 == 0 || year % 400 == 0) && (year % 100 != 0)) {
                    monthDays = 29;
                    nextDay += 29;
                } else{
                    monthDays = 28;

                    nextDay += 28;}}
            if (i == 3){
                monthDays = 31;
                month = "March";
                firstDay = nextDay;
                nextDay += 31;}
            if (i == 4){
                monthDays = 30;
                month = "April";
                firstDay = nextDay;
                nextDay += 30;
            }

            if (i == 5){
                monthDays = 31;
                month = "May";
                firstDay = nextDay;
                nextDay += 31;}
            if (i == 6){
                monthDays = 30;
                month = "June";
                firstDay = nextDay;
                nextDay += 30;}
            if (i == 7){
                monthDays = 31;
                month = "July";
                firstDay = nextDay;
                nextDay  += 31;}
            if (i == 8){
                monthDays = 31;
                month = "August";
                firstDay = nextDay;
                nextDay += 31;}
            if (i == 9){
                monthDays = 30;
                month = "September";
                firstDay =nextDay;
                nextDay += 30;}
            if (i == 10){
                monthDays = 31;
                month = "October";
                firstDay = nextDay;
                nextDay += 31;}
            if (i == 11){
                monthDays = 30;
                month = "November";
                firstDay = nextDay ;
                nextDay+= 30;}
            if (i == 12){
                monthDays = 31;
                month = "December";
                firstDay = nextDay;}
            int length = 0;
            System.out.println("           "+month + " " + year);
            System.out.println("Sun    Mon    Tue    Wed    Thu    Fri    Sat");
                int checker = firstDay % 7;
                if (checker == 1){
                    length = 1;

                    System.out.print("       ");}
                    //dayOfTheWeek = "Monday";

                else if (checker == 2){
                    length = 2;
                    System.out.print("              ");}
                else if (checker == 3){
                    length = 3;
                    System.out.print("                     ");}

                else if (checker == 4){
                    length = 4;
                    System.out.print("                            ");}

                else if (checker == 5){
                    length = 5;
                    System.out.print("                                   ");}
                else if (checker == 6){
                    System.out.print("                                          ");
                length = 6;}
                //else if (checker == 0)
                //{length = 0;}
            for (int j = 1; j <= monthDays; j++){
                if (length < 7){
                    System.out.printf("%3s    ",j);
                    length += 1;}
                else{
                    System.out.printf("\n%3s    ",j);
                    length = 1;
                }





            }
            System.out.println();


        }}}
