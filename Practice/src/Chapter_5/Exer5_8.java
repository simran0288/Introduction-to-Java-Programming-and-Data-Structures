package Chapter_5;
import java.util.Scanner;

public class Exer5_8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int n = input.nextInt();
        double highest = 0;
        String student = "";
        for (int i = 0; i < n; i++){
            System.out.println("Enter the name of the student: ");
            String name = input.next();
            System.out.println("Enter the score of the student: ");
            double score = input.nextDouble();
            if (score > highest){
                highest = score;
                student = name;
            }
        }
        System.out.println(student+" got highest score of: " + highest);
    }
}
