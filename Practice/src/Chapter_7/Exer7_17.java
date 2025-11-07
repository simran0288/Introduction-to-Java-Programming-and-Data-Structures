package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_17 {
    public static void main(String[] args) {
        System.out.println("Enter the number of students: ");
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        String[] names = new String[length];
        System.out.println("Enter students' names: ");
        for (int i = 0; i < length; i++){
            names[i] = sc.next();
        }
        double[] scores = new double[length];
        System.out.println("Enter students' scores: ");
        for (int i = 0; i < length; i++){
            scores[i] = sc.nextDouble();
        }
        sc.close();
        for (int i = 0; i < length; i++){
            for (int j = i + 1; j < length; j++){
                if (scores[j] > scores[i]){
                    double tempr = scores[i];
                    scores[i] = scores[j];
                    scores[j] = tempr;
                    String temp = names[i];
                    names[i] = names[j];
                    names[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(names));
    }

}
