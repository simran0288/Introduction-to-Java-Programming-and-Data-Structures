package Chapter_12;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Exer12_20 {
    public static void main(String[] args) throws IOException {
        String directoryName = "/Users/akashvirk/IdeaProjects/demo/Practice/src/Chapter_13";
        File directory = new File(directoryName);
        if (directory.exists() && directory.isDirectory()) {
            String[] files = directory.list();
            System.out.println(Arrays.toString(files));
            for (String packageName : files){
                StringBuilder naam1 = new StringBuilder();
                naam1.append(directoryName).append("/").append(packageName);
                File paci = new File(String.valueOf(naam1));
                if (paci.exists() && paci.isDirectory()){
                    StringBuilder fileText = new StringBuilder();
                    String[] fileNames = paci.list();

                    for (String fileName: fileNames) {
                        //fileText.append("package ").append(packageName).append(";\n");
                        StringBuilder naam = new StringBuilder();
                        naam.append(naam1).append("/").append(fileName);
                        File pac = new File(String.valueOf(naam));
                        if (pac.exists()) {
                            Scanner reader = new Scanner(pac);
                            int line = 0;
                            while (reader.hasNext()){
                                String texttt = reader.nextLine();
                                if (line != 0){
                                    fileText.append(texttt).append("\n");
                                }
                                line++;
                            }
                            reader.close();
                            System.out.println(fileText);
                            if (pac.canWrite()) {
                                PrintWriter writer = new PrintWriter(pac);
                                writer.write(fileText.toString());
                                writer.close();
                                fileText.setLength(0);
                            }
                        }
                    }
                    //chapter++;
                }
            }
        }
    }
}
