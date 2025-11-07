package Chapter_12;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Exer12_25 {
    public static void main(String[] args) {
        String[] ranks = {"assistant", "associate", "full"};
        double faculty = 0;
        double assistantSalary = 0;
        int assistants = 0;
        double associateSalary = 0;
        int associates = 0;
        double fullSalary = 0;
        int full = 0;
        int total = 0;
        try{
            URL url = new URL("https://liveexample.pearsoncmg.com/data/Salary.txt");
            Scanner reader = new Scanner(url.openStream());
            while (reader.hasNextLine()){
                String firstName = reader.next();
                String lastName = reader.next();
                String rank = reader.next();
                double salary = reader.nextDouble();
                if (rank.equals(ranks[0])){
                    assistantSalary += salary;
                    assistants++;
                }
                else if (rank.equals(ranks[1])){
                    associateSalary += salary;
                    associates++;
                }
                else{
                    fullSalary += salary;
                    full++;
                }
                faculty += salary;
                total++;
            }

        }
        catch (MalformedURLException e){
            System.out.println("Invalid URL");
        }
        catch (IOException  r){
            System.out.println("Can not open URL.");
        }
        double averAssis = assistantSalary / assistants;
        double averAssoc = associateSalary / associates;
        double averFull = fullSalary / full;
        double averFaculty = faculty / total;
        System.out.println("Assistant Prof salary = " + assistantSalary);
        System.out.println("Associate Prof salary = " + associateSalary);
        System.out.println("Full Prof salary = " + fullSalary);
        System.out.println("Faculty salary = " + faculty);
        System.out.println("Average salary for assistant professor = "+averAssis);
        System.out.println("Average salary for associate professor = "+averAssoc);
        System.out.println("Average salary for full professor = "+averFull);
        System.out.println("Average salary for faculty = "+averFaculty);



    }
}
