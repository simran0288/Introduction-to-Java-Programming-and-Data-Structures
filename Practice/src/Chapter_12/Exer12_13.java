package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Exer12_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file name");
        String filename = sc.next();
        int chars = 0;
        int words = 0;
        int lines = 0;
        try {
            Scanner reader = new Scanner(new File(filename));
            while (reader.hasNext()) {
                String line = reader.nextLine();
                Scanner lineReader = new Scanner(line);
                chars += line.length();
                while (lineReader.hasNext()) {
                    String word = lineReader.next();
                    words++;
                }
                lines++;
            }
            System.out.println("Chars, Words and lines = "+chars+" "+words+" "+lines);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");        }
    }
}
