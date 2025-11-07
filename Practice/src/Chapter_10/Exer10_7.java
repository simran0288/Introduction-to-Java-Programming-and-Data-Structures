package Chapter_10;

import Chapter_9.Account;

import java.util.Arrays;
import java.util.Scanner;

public class Exer10_7 {
    public static void main(String[] args) {
        Account[] array = new Account[10];
        for (int i = 0; i < 10; i++){
            array[i] = new Account(i, 100);
        }
        System.out.println(Arrays.toString(array));
        Scanner sc = new Scanner(System.in);

        boolean loop = true;
        Account obj = array[0];
        while (loop) {
            System.out.println("Enter an Id: ");
            int id = sc.nextInt();
            boolean found = false;
            for (int i = 0; i < array.length; i++) {
                obj = array[i];
                if (obj.getId() == id) {
                    found = true;
                }
            }
            while (!found) {
                System.out.println("Enter a valid Id: ");
                id = sc.nextInt();
                for (int i = 0; i < array.length; i++) {
                    obj = array[i];
                    if (obj.getId() == id) {
                        found = true;
                    }
                }
            }
                System.out.println("Main menu\n" +
                        "1: check balance\n" +
                        "2: withdraw\n" +
                        "3: deposit\n" +
                        "4: exit\n" +
                        "Enter a choice: ");
                int option = sc.nextInt();
                while (option != 4) {
                    if (option == 1) {
                        System.out.println("Balance = " + obj.getBalance());
                    } else if (option == 2) {
                        System.out.println("Enter an amount to withdraw: ");
                        double amount = sc.nextDouble();
                        obj.withdraw(amount);
                    } else if (option == 3) {
                        System.out.println("Enter an amount to deposit ");
                        double amount = sc.nextDouble();
                        obj.deposit(amount);
                    } else
                        System.out.println("Invalid input.");
                    System.out.println("Main menu\n" +
                            "1: check balance\n" +
                            "2: withdraw\n" +
                            "3: deposit\n" +
                            "4: exit\n" +
                            "Enter a choice: ");
                    option = sc.nextInt();
                }
        }
    }
}

