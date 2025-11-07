package Chapter_5;
import java.util.Scanner;

public class Exer5_41 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter all integers to find the maximum integer from" +
                "(Enter 0 to stop): ");
        int num = sc.nextInt();
        int largest = num;
        int count = 1;
        if (num == 0) System.out.println("No numbers are entered except 0.");
        else{
        while (num != 0){
            num = sc.nextInt();
            if (num > largest){
                largest = num;
                count = 1;}
            else if (num == largest)
                count += 1;
        }
        System.out.println("The largest number is "+largest);
        System.out.println("The occurence count of the largest number is "+count);}
    }
}
