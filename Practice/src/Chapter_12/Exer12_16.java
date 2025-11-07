package Chapter_12;
import java.io.*;
import java.util.*;

public class Exer12_16 {
    public static void main(String[] args) throws Exception {
        // Check command line parameter usage
        if (args.length != 3) {
            System.out.println("Usage: java ReplaceText sourceFile targetFile oldStr newStr");
            System.exit(1);
        }
        // Check if source file exists
        File sourceFile = new File(args[0]);
        if (!sourceFile.exists()) {
            System.out.println("Source file " + args[0] + " does not exist");
            System.exit(2);
        }
        StringBuilder text = new StringBuilder();

        try (
                Scanner input = new Scanner(sourceFile);
        ) {
            while (input.hasNext()) {
                String s1 = input.nextLine();
                String s2 = s1.replaceAll(args[1], args[2]);
                text.append(s2).append("\n");
            }
        }
        try{
            PrintWriter output = new PrintWriter(sourceFile);
            output.write(text.toString());
            System.out.println("Complete");
            output.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}
