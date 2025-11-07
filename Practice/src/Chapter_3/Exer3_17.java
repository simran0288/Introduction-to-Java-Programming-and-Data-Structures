import java.util.Scanner;

public class Exer3_17 {
    public static void main(String[] args) {
        int computer = (int) (Math.random() * 3);
        String comP = "";
        switch (computer) {
            case 0: comP = "scissor"; break;
            case 1: comP = "rock"; break;
            case 2: comP = "paper"; break;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 0, 1, or 2 representing scissor, rock, and paper ");
        System.out.println(comP);
        int user = sc.nextInt();
        String userIs = "";
        switch (user) {
            case 0: userIs = "scisoor"; break;
            case 1: userIs = "rock"; break;
            case 2: userIs = "paper"; break;
        }
        if (comP.equals(userIs)) {
            System.out.println("Computer is " + comP+". You are "+userIs+". It is a draw");
        }
        else if (computer == 0 && user == 2)
            System.out.println("Computer is " + comP+". You are "+userIs+". Computer won.");
        else if (computer == 1 && user == 2)
            System.out.println("Computer is " + comP+". You are "+userIs+". You won.");
        else if (user == 1 && computer == 2)
            System.out.println("Computer is " + comP+". You are "+userIs+". Computer won.");
        else if (user == 1 && computer == 0)
            System.out.println("Computer is " + comP+". You are "+userIs+". You won.");
        else if (user == 0 && computer == 1)
            System.out.println("Computer is " + comP+". You are "+userIs+". Computer won.");
        else if (user == 0 && computer == 2)
            System.out.println("Computer is " + comP+". You are "+userIs+". You won.");
    }
}
