package Chapter_6;

public class Exer6_33 {
    public static void main(String[] args) {
        System.out.println("Current date is : "+currentDate()+"-"+currentMonth()+"-"+currentYear());
        int hours = (int) totalHours() % 24;
        int minutes = (int) totalMinutes() % 60;
        int seconds = (int) totaltSecondS()%60;
        System.out.println("Current time is: "+hours+":"+minutes+":"+seconds);
    }
    public static long totaltSecondS(){
        long milliSeconds = System.currentTimeMillis();
        long seconds = milliSeconds/1000;
        return seconds;}


    public static long totalMinutes(){
        long minutes = totaltSecondS()/60;
        return minutes;}

    public static long totalHours(){
        long hours = totalMinutes()/60;
        return hours;
    }

    public static long totalDays(){
        long days = totalHours()/24;
        return days;
    }

    public static long currentYear(){
        int startYear = 1970;
        long days = totalDays();
        int year = startYear;
        for (year = startYear; days > 365; year++) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                days -= 366;
            }
            else
                days -= 365;
        }
        return year;
    }

    public static long currentYearDays() {
        int startYear = 1970;
        long days = totalDays();
        int year = startYear;
        for (year = startYear; days > 365; year++) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                days -= 366;
            } else
                days -= 365;
        }
        return days;
    }

    public static int currentMonth(){
        long days = currentYearDays();
        int month = 0;
        long year = currentYear();
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            if (days <= 31)
                month = 1;
            else if (days <= 31 + 29)
                month = 2;
            else if (days <= 31 + 29 + 31)
                month = 3;
            else if (days <= 31 + 29 + 31 + 30)
                month = 4;
            else if (days <= 31 + 29 + 31 + 30 + 31)
                month = 5;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30)
                month = 6;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31)
                month = 7;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31)
                month = 8;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30)
                month = 9;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31)
                month = 10;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30)
                month = 11;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30 + 31)
                month = 12;
        }
        else {
            if (days <= 31)
                month = 1;
            else if (days <= 31 + 28)
                month = 2;
            else if (days <= 31 + 28 + 31)
                month = 3;
            else if (days <= 31 + 28 + 31 + 30)
                month = 4;
            else if (days <= 31 + 28 + 31 + 30 + 31)
                month = 5;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30)
                month = 6;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31)
                month = 7;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31)
                month = 8;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30)
                month = 9;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31)
                month = 10;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30)
                month = 11;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30 + 31)
                month = 12;}
        return month;
    }
    public static int currentDate() {
        int days = (int) currentYearDays();
        int date = 0;
        long year = currentYear();
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            if (days <= 31)
                date = days;
            else if (days <= 31 + 29)
                date = days - 31;
            else if (days <= 31 + 29 + 31)
                date = days - 31 - 29;
            else if (days <= 31 + 29 + 31 + 30)
                date = days - 31 - 29 - 31;
            else if (days <= 31 + 29 + 31 + 30 + 31)
                date = days - 31 - 29 - 31 - 30;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30)
                date = days - 31 - 29 - 31 - 30 - 31;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31)
                date = days - 31 - 29 - 31 - 30 - 31 - 30;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31)
                date = days - 31 - 29 - 31 - 30 - 31 - 30 - 31;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30)
                date = days - 31 - 29 - 31 - 30 - 31 - 30 - 31 - 31;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31)
                date = days - 31 - 29 - 31 - 30 - 31 - 30 - 31 - 31 - 30;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30)
                date = days - 31 - 29 - 31 - 30 - 31 - 30 - 31 - 31 - 30 - 31;
            else if (days <= 31 + 29 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30 + 31)
                date = days - 31 - 29 - 31 - 30 - 31 - 30 - 31 - 31 - 30 - 31 - 30;
        } else {
            if (days <= 31)
                date = days;
            else if (days <= 31 + 28)
                date = days - 31;
            else if (days <= 31 + 28 + 31)
                date = days - 31 - 28;
            else if (days <= 31 + 28 + 31 + 30)
                date = days - 31 - 28 - 31;
            else if (days <= 31 + 28 + 31 + 30 + 31)
                date = days - 31 - 28 - 31 - 30;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30)
                date = days - 31 - 29 - 31 - 30 - 31;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31)
                date = days - 31 - 28 - 31 - 30 - 31 - 30;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31)
                date = days - 31 - 28 - 31 - 30 - 31 - 30 - 31;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30)
                date = days - 31 - 28 - 31 - 30 - 31 - 30 - 31 - 31;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31)
                date = days - 31 - 28 - 31 - 30 - 31 - 30 - 31 - 31 - 30;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30)
                date = days - 31 - 28 - 31 - 30 - 31 - 30 - 31 - 31 - 30 - 31;
            else if (days <= 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30 + 31)
                date = days - 31 - 28 - 31 - 30 - 31 - 30 - 31 - 31 - 30 - 31 - 30;
        }
        return date;
    }
}
