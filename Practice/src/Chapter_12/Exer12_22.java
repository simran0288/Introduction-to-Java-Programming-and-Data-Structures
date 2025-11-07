package Chapter_12;
import java.io.*;
import java.util.*;

public class Exer12_22 {
    public static void main(String[] args) throws Exception {
        // Check command line parameter usage
        if (args.length != 3) {
            System.out.println("Invalid arguments");
            System.exit(1);
        }

        // Check if source directory exists
        File sourceFile = new File(args[0]);
        if (!sourceFile.exists() || !sourceFile.isDirectory()) {
            System.out.println("Source directory " + args[0] + " does not exist");
            System.exit(2);
        }

        // Get list of files in the source directory
        String[] files = sourceFile.list();

        // If files exist in the directory
        if (files != null && files.length > 0) {
            for (String fileName : files) {
                File file = new File(sourceFile, fileName);  // Get the file path

                // Check if it is a file and not a directory
                if (file.isFile()) {
                    StringBuilder text = new StringBuilder();

                    try (Scanner input = new Scanner(file)) {
                        while (input.hasNext()) {
                            String s1 = input.nextLine();
                            String s2 = s1.replaceAll(args[1], args[2]);  // Replace oldString with newString
                            text.append(s2).append("\n");
                        }
                    } catch (FileNotFoundException e) {
                        System.out.println("File not found: " + fileName);
                        continue;
                    }

                    // Write the updated content back to the file
                    try (PrintWriter output = new PrintWriter(file)) {
                        output.write(text.toString());
                    } catch (IOException e) {
                        System.out.println("Error writing to file: " + fileName);
                    }
                }
            }

            System.out.println("Completed replacing text in files.");
        } else {
            System.out.println("No files found in the directory.");
        }
    }
}
