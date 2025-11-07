package Chapter_6;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Exer6_37 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.println("Enter a width: ");
        int width = input.nextInt();
        System.out.println(format(number, width));

    }
    public static String format(int number, int width){
        String value = String.valueOf(number);
        int length = value.length();
        if (length > width){
            return value;
        }
        String output = "";
        for (int i = 0; i < width - length; i++){
            output += "0";
        }
        output += value;
        return output;
    }
}
