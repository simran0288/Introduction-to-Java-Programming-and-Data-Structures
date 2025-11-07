package Chapter_5;
import java.util.Scanner;

public class Exer5_51 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first string: ");
        String first = input.nextLine();
        System.out.println("Enter the second string: ");
        String second = input.nextLine();
        int length1 = first.length();
        int length2 = second.length();
        int length = Math.min(length1, length2);

        String output = "";
        for (int i = 0; i < length; i++) {
            char char1 = first.charAt(i);
            char char2 = second.charAt(i);
            if (char1 == char2) {
                output += char1;
            }
            else {
                i = length;
            }


        }
       if (output != ""){
           System.out.println("The common prefix is "+output);
       }
       else
           System.out.println(first+" "+second+" has no common prefix");
    }
}
