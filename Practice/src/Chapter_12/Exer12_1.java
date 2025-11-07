package Chapter_12;

public class Exer12_1 {
    /** Main method */
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java Calculator operand1 operator operand2");
            System.exit(1);}
        if (isNumeric(args[0])){
            int operand1 = Integer.parseInt(args[0]);
            if (isNumeric(args[2])){
                int result = 0;
                int operand2 = Integer.parseInt(args[2]);
                if (args[1].charAt(0) == '+') {
                    result = operand1 + operand2;
                } else if (args[1].charAt(0) == '-') {
                    result = operand1 - operand2;
                } else if (args[1].charAt(0) == '*') {
                    result = operand1 * operand2;
                } else if (args[1].charAt(0) == '/') {
                    result = operand1 / operand2;
                } else
                    System.out.println("Invalid operator " + args[1].charAt(0));
                if (args[1].charAt(0) == '+' || args[1].charAt(0) == '-' || args[1].charAt(0) == '*' || args[1].charAt(0) == '/') {
                    System.out.println(operand1 + " " + args[1].charAt(0) + " " + operand2 + " = " + result);
                }
            }
            else
                System.out.println("Wrong input: "+args[2]);
        }
        else{
            System.out.println("Wrong input: "+args[0]);
        }
    }
    public static boolean isNumeric(String num){
        try {
            Integer.parseInt(num);
            return true; // Valid integer
        } catch (NumberFormatException e) {
            return false; // Invalid integer
        }
    }
}
