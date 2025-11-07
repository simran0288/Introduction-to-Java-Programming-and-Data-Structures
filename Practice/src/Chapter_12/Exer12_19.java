package Chapter_12;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Exer12_19 {
    public static void main(String[] args) {
        int count = 0;
        try{
            URL url = new URL(" https://liveexample.pearsoncmg.com/data/Lincoln.txt");
            Scanner input = new Scanner(url.openStream());
            while (input.hasNext()){
                String word = input.next();
                if (Character.isLetter(word.charAt(0)))
                    count++;
            }
            input.close();
        } catch (MalformedURLException e) {
            System.out.println("Invalid URL");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(count);
    }
}
