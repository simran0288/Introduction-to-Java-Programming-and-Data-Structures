package Chapter_6;

import java.util.Scanner;

public class Exer6_31 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = input.nextLong();
        if (isValid(n))
            System.out.println("Valid");
        else
            System.out.println("Invalid");
    }
    /** Return true if the card number is valid */
    public static boolean isValid(long number){
        if (((sumOfDoubleEvenPlace(number) + sumOfOddPlace(number)) % 10 == 0) && ((getSize(number) >= 13) &&
                (getSize(number) <= 16)) && (prefixMatched(number, 4) || prefixMatched(number, 5) || prefixMatched(number, 6) || prefixMatched(number, 37))) {
            return true;
        }
        return false;
    }



    /** Get the result from Step 2 */
    public static int sumOfDoubleEvenPlace(long number){
        int length = getSize(number);
        int sum = 0;
        for (int i = length-2; i >= 0 ; i -= 2) {
            char value = String.valueOf(number).charAt(i);
            int num = 2 * Character.getNumericValue(value);
            int temp = getDigit(num);
            sum += temp;
        }
        return sum;
    }



    /** Return this number if it is a single digit, otherwise,
     * return the sum of the two digits */
    public static int getDigit(int number){
        String char2 = String.valueOf(number);
        int sum =  0;
        if (char2.length() > 1){
            int num1 = Integer.parseInt(String.valueOf(char2.charAt(0)));
            int num2 = Integer.parseInt(String.valueOf(char2.charAt(1)));
            sum = num1 + num2;
        }
        else
            sum = number;
        return sum;
    }


    /** Return sum of odd-place digits in number */
    public static int sumOfOddPlace(long number){
        String str = String.valueOf(number);
        int sum = 0;
        for (int i = str.length()-1; i >= 0 ; i -= 2) {
            sum += Integer.parseInt(String.valueOf(str.charAt(i)));
        }
        return sum;
    }

    /** Return true if the number d is a prefix for number */
    public static boolean prefixMatched(long number, int d){
        int length = getSize(d);
        int prefix = Integer.parseInt(String.valueOf(number).substring(0, length));
        if (prefix == d){
            return true;
        }
        return false;
    }

    /** Return the number of digits in d */
    public static int getSize(long d){
        String str = String.valueOf(d);
        int len = str.length();
        return len;
    }


    /** Return the first k number of digits from number. If the
     * number of digits in number is less than k, return number. */
    public static long getPrefix(long number, int k){
        int len = getSize(number);
        if (len < k){
            return number;
        }
        long prefix = Long.parseLong(String.valueOf(number).substring(0, k));
        return prefix;
        }
}
