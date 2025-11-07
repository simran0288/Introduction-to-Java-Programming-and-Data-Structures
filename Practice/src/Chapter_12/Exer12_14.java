package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Exer12_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file name");
        String filename = sc.next();
        int totalNum = 0;
        double sum = 0;
        double average = 0;
        try {
            Scanner reader = new Scanner(new File(filename));
            while (reader.hasNext()) {
                    double score = reader.nextDouble();
                    sum += score;
                    totalNum++;
            }
            average = sum / totalNum;
            System.out.println("Sum and average = "+sum+" "+average);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");        }
    }
}
