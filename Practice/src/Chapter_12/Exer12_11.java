package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Exer12_11 {

    public static void main(String[] args) {
        // Create a scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Step 1: Ask user for the filename and word to remove
        System.out.print("Enter the filename: ");
        String fileName = input.nextLine();  // User-provided filename

        System.out.print("Enter the word to remove: ");
        String wordToRemove = input.nextLine();  // User-provided word to remove

        // Step 2: Create a new file and write content into it


        // Step 3: Reopen the file, read content, replace the specified word, and update the file
        StringBuilder content = new StringBuilder();
        try {
            Scanner fileScanner = new Scanner(new File(fileName));

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                content.append(line.replaceAll(wordToRemove, "")).append(System.lineSeparator());
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        }

        // Step 4: Write the modified content back to the file
        try {
            PrintWriter writer = new PrintWriter(fileName);
            writer.write(content.toString());
            writer.close();  // Close the writer to save the updated content

            System.out.println("\nModified content has been written back to the file.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Complete");
    }
}
