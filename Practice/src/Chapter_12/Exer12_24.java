package Chapter_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Exer12_24 {
    public static void main(String[] args) {
        try{
            PrintWriter file = new PrintWriter(new File("Salary.txt"));
            String[] ranks = {"assistant", "associate", "full"};
            for (int i = 1; i <= 1000; i++){
                String name = "FirstName"+i+" LastName"+i;
                file.write(name+" ");
                String rank = ranks[(int) (Math.random() * 3)];
                file.write(rank+" ");
                double salary = 0;
                if (rank.equals(ranks[0])) {
                    salary =  ((int) (5000000 + Math.random() * 3000100)) / 100.00;
                }
                else if (rank.equals(ranks[1])) {
                    salary =  ((int) (6000000 + Math.random() * 5000100)) / 100.00;
                }
                else{
                    salary =  ((int) (7500000 + Math.random() * 5500100)) / 100.00;
                }
                file.write(salary+"\n");
            }
            file.close();


        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
