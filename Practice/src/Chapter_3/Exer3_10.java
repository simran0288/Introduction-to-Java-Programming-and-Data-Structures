import java.util.Scanner;

public class Exer3_10{
    public static void main(String[] args){
        int num1 = (int) (Math.random() * 101);
        int num2 = (int) (Math.random() * 101);
        Scanner input = new Scanner(System.in);
        System.out.println("What is " + num1 + " + " + num2 + "?  ");
        int userInput = input.nextInt();
        int answer = num1 + num2;
        if(userInput == answer){
            System.out.println("You are correct!");
        }
        else{
            System.out.println("You are incorrect!");
            System.out.println("The answer is: " + answer);
        }

    }
}
