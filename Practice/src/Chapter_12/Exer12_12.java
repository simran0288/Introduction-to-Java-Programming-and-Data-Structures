package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Exer12_12 {
    public static void main(String[] args) {
//        if (args.length != 1){
//            System.out.println("Invalid arguments. Terminating...");
//            System.exit(0);
//        }
        String filename = "johnny";
        StringBuilder string = new StringBuilder();
        try{
            Scanner sc = new Scanner(new File(filename));
            while (sc.hasNext()){
                String line = sc.nextLine();
                System.out.println(line);
                if (!line.trim().isEmpty() && line.trim().charAt(0) == '{'){
                    string.append('{').append(line.replace("{", ""));
                }
                else
                    if (!line.isBlank())
                        string.append("\n").append(line);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        try{
            PrintWriter writer = new PrintWriter(filename);
            writer.write(string.toString());
            System.out.println("Complete");
            writer.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
