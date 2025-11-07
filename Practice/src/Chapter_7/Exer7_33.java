package Chapter_7;

import java.util.Scanner;
public  class Exer7_33 {
    public static void main(String[] args) {
        System.out.println("Enter a year: ");
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        String[] arr = {"monkey", "rooster", "dog", "pig", "rat",
                "ox", "tiger", "rabbit", "dragon", "snake", "horse", "sheep"};
        System.out.println(arr[(year % 12)]);
    }
}