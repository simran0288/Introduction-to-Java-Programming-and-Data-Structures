package Chapter_12;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class Exer12_23 {
    public static void main(String[] args) {
        double sum = 0;
        int total  = 0;
        try{
            URL url = new URL("https://liveexample.pearsoncmg.com/data/Scores.txt");
            Scanner reader = new Scanner(url.openStream());
            while (reader.hasNext()){
                sum += reader.nextDouble();
                total++;
            }
            reader.close();

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL");
        } catch (IOException e) {
            System.out.println("Can't open URL");
        }
        double average = sum / total;
        System.out.println("Sum = "+sum);
        System.out.println("Average = "+average);
    }
}
