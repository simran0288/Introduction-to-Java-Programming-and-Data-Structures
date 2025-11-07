package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Exer12_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file name: ");
        String fileName = sc.nextLine();
        Integer[] counts = new Integer[]{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};

        try{
            File file = new File(fileName);
            Scanner reader = new Scanner(file);
            while (reader.hasNext()){
                String line = reader.nextLine();
                for (int i = 0; i < line.length(); i++){
                    char letter = line.charAt(i);
                    if (Character.isAlphabetic(letter)){
                        int num = ((int) Character.toUpperCase(letter)) - 65;
                        counts[num] = counts[num] + 1;
                    }
                }
            }
            reader.close();
        }
        catch (FileNotFoundException e){
            System.out.println("File not found.");
        }
        int index = 0;
        for (char i = 'A'; i <= 'Z'; i++){
            System.out.println("Number of "+i+"s: "+counts[index]);
            index++;
        }
    }
}
