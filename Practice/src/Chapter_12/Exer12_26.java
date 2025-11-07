package Chapter_12;

import java.io.File;
import java.util.Scanner;

public class Exer12_26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter directory name");
        String directory = sc.next();
            File direc = new File(directory);
            if (direc.isDirectory() && direc.exists()){
                System.out.println("Directory already exists.");
               // System.out.println(direc.getAbsolutePath());
            }
            else{
                direc.mkdirs();
//                System.out.println(direc.exists());
//                System.out.println(direc.getAbsolutePath());
                System.out.println("Directory created successfully");
            }
        }

}
