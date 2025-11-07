package Chapter_12;
import java.util.Scanner;


public class Exer12_8 {
    /** Main method */
    public static void main(String[] args) {
        // Create a scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a hex number
        System.out.print("Enter a hex number: ");
        String hex = input.next();
        try {
            // Convert the hex string to uppercase and pass it to hexToDecimal method
            int decimal = hexToDecimal(hex.toUpperCase());
            System.out.println("The decimal value for hex number " + hex + " is " + decimal);
        } catch (HexFormatException e) {
            // If the hex string is invalid, catch the exception and display a message
            System.out.println("Not a hex number");
        }

        // Convert the hex string to uppercase and pass it to hexToDecimal method
    }

    /** Convert hex string to decimal */
    public static int hexToDecimal(String hex) throws HexFormatException {
        int decimalValue = 0;
        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i);
            decimalValue = decimalValue * 16 + hexCharToDecimal(hexChar);
        }
        return decimalValue;
    }

    /** Convert a hex character to decimal */
    public static int hexCharToDecimal(char ch) throws HexFormatException {
        if (ch >= 'A' && ch <= 'F') {
            // Convert hex letter (A-F) to decimal value (10-15)
            return 10 + ch - 'A';
        } else if (ch >= '0' && ch <= '9'){
            // Convert numeric hex character (0-9) to its decimal value
            return ch - '0';
        }
        else
            throw new HexFormatException("Not a hex number");
    }
}
class HexFormatException extends Exception{
    public HexFormatException(String message){
        super(message);
    }
}
