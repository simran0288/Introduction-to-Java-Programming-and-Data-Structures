package Chapter_5;
import java.util.Scanner;

public class Exer5_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int correctCount = 0;
        long startTime = System.currentTimeMillis();
        long endTime = 0;
        String output = "";
        String bool = "";
        for (int i = 1; i <=10; i++){
            int one = 1 + (int)(Math.random()*16);
            int two = 1 + (int)(Math.random()*15);
            int answer = one + two;
            System.out.println("What is "+one +"+"+two+"?");
            int answer2 = input.nextInt();
            if (answer == answer2){
                correctCount++;
                bool = "Correct";
                System.out.println("You are correct!");
            }
            else{
                bool = "Wrong";
                System.out.println(one + "+" + two + "should be " + answer);
            }
            endTime = System.currentTimeMillis();
            output += "\n "+ one + "+" + two + " = " + answer + " " + bool;
        }
        long time = endTime - startTime;
        System.out.println("Correct count is "+correctCount);
        System.out.println("Time taken is "+time/1000+" seconds");
        System.out.println(output);

    }
}
