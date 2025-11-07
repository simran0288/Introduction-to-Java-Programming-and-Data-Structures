package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer12_21 {
    public static void main(String[] args) {
        boolean sorted = true;
        ArrayList<String> nonSorted = new ArrayList<>();
        try{
            Scanner reader = new Scanner(new File("SortedStrings.txt"));
            String previous = "";
            while (nonSorted.size() < 2 && reader.hasNext()){
                String line = reader.nextLine();
                if (line.compareTo(previous) < 1){
                    sorted = false;
                    if (nonSorted.size() < 2)
                        nonSorted.add(line);
                    else
                        return;
                }
                previous = line;
            }
            reader.close();

        }
        catch (FileNotFoundException e){
            System.out.println("File not found");
        }
        if (!sorted)
            System.out.println("Not sorted "+ nonSorted);
        else
            System.out.println("Sorted.");
    }
}
