package Chapter_12;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;

public class Exer12_32 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> girls = new ArrayList<>();
        ArrayList<ArrayList<String>> boys = new ArrayList<>();

        for (int year = 2010; year >= 2001; year--) {
            String fileName = "https://liveexample.pearsoncmg.com/data/babynamesranking" + year + ".txt";
            ArrayList<String> girl = new ArrayList<>();
            ArrayList<String> boy = new ArrayList<>();
            try {
                URL url = new URL(fileName);
                Scanner reader = new Scanner(url.openStream());
                int rank = 0;
                while (reader.hasNextLine() && rank < 5) {
                    String[] line = reader.nextLine().split("\t");
                    //System.out.println(line[3]);
                    girl.add(line[3]);
                    boy.add(line[1]);
                    rank++;
                }
                reader.close();
                girls.add(girl);
                boys.add(boy);
            } catch (MalformedURLException e) {
                System.out.println("Invalid URL");
            } catch (IOException w) {
                System.out.println("Can not open URL");
            }
        }
        System.out.print("Year\t");
        for (int i = 1; i <= 5; i++){
            System.out.printf("Rank %-10s",i);
        }
        for (int i = 1; i <= 5; i++){
            System.out.printf("Rank %-10s",i);
        }
        System.out.println();
        int num = 0;
        for (int year = 2010; year >= 2001; year--) {
            System.out.print(year + "\t");
            for (int i = 0; i < 5; i++) {
                System.out.printf("%-15s",girls.get(num).get(i));
            }
            for (int i = 0; i < 5; i++) {
                System.out.printf("%-15s",boys.get(num).get(i));
            }
            num++;
            System.out.println();
        }
    }
}