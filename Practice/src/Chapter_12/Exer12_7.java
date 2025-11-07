package Chapter_12;

import java.util.Scanner;

public class Exer12_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter binary string ");
        String binary = sc.next();
        try {
            int decimal = bin2Dec(binary);
            System.out.println(decimal);
        }
        catch (NumberFormatException e){
            System.out.println("Not a binary number");
        }
    }

    public static int bin2Dec(String binary) {
        int power = 0;
        int decimal = 0;
        for (int i = binary.length() - 1; i >= 0; i--) {
            char num1 = (binary.charAt(i));
            if (num1 == '1' || num1 == '0') {
                int num = Integer.parseInt(String.valueOf(num1));
                int value = (int) Math.pow(2, power) * num;
                decimal += value;
                power++;
            } else
                throw new NumberFormatException("Not a binary number...");
        }
        return decimal;
    }
}
