package Chapter_7;

import java.util.Scanner;

public class Exer7_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the integers between 1 and 100(Enter negative number to stop): ");
        int[] arrays = new int[100];
        int number = sc.nextInt();
        int i = 0;
        double sum = 0.0;
        while (number > 0) {
            arrays[i] = number;
            sum += number;
            i++;
            number = sc.nextInt();
        }
        int total = i;
        double average = sum / total;
        int above = 0;
        int below = 0;
        for (int j = 0; j < i; j++) {
            if (arrays[j] >= average)
                above++;
            else
                below++;
        }
        System.out.println(above + " students scored above or equal to average grades and " + below +
                " students scored below average grades.");

    }
}
