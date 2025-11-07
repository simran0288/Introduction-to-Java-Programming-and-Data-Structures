package Chapter_12;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class Exer12_31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year: ");
        int year = sc.nextInt();
        System.out.println("Enter the gender: (M) for male and (F) for female: ");
        char gender = sc.next().charAt(0);
        System.out.println("Enter the name: ");
        String name = sc.next();
        String fileName = "https://liveexample.pearsoncmg.com/data/babynamesranking"+year+".txt";
        try {
            URL url = new URL(fileName);
            Scanner reader = new Scanner(url.openStream());
            while (reader.hasNextLine()){
                String[] line = reader.nextLine().split("\t");
                if (gender == 'M'){
                    if (name.equals(line[1])){
                        System.out.println(name+" is ranked #"+line[0]+" in year "+year);
                        return;
                    }
                }
                if (gender == 'F'){
                    if (name.equals(line[3])){
                        System.out.println(name+" is ranked #"+line[0]+" in year "+year);
                        return;
                    }
                }
            }
            System.out.println(name+" not ranked in given year");
            reader.close();
        }
        catch (MalformedURLException e){
            System.out.println("Invalid URL");
        }catch (IOException w){
            System.out.println("Can not open URL");
        }
    }
}
