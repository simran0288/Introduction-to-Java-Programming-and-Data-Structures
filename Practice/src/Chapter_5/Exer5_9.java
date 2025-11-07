package Chapter_5;
import java.util.Scanner;

public class Exer5_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int n = input.nextInt();
        double highest = 0;
        double secondHighest = 0;
        String student = "";
        String student2 = "";
        for (int i = 0; i < n; i++){
            System.out.println("Enter the name of the student: ");
            String name = input.next();
            System.out.println("Enter the score of the student: ");
            double score = input.nextDouble();
            if (score > highest){
                highest = score;
                student = name;
            }
            else if (score > secondHighest){
                secondHighest = score;
                student2 = name;
            }
        }
        System.out.println(student+" got highest score of: " + highest);
        System.out.println(student2+" got second highest score of: " + secondHighest);
    }
}
