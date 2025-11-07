package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Exer12_15 {
    public static void main(String[] args) {
        try{
            PrintWriter file = new PrintWriter(new File("Exercise12_15.txt"));
            for (int i  = 0; i < 100; i++){
                int num = (int) (Math.random() * 100);
                file.print(num);
                System.out.println(num);
                if (i < 99)
                    file.write(" ");
            }
            file.close();
        }
        catch (IOException e){
            System.out.println("Can't create file.");
        }
        Integer[] array = new Integer[100];
        int index = 0;
        try{
            Scanner text = new Scanner(new File("Exercise12_15.txt"));
            while (text.hasNext()){
                array[index] = text.nextInt();
                index++;
            }
        }
        catch (FileNotFoundException e){
            System.out.println("Can't open file");
        }
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
    }
}
