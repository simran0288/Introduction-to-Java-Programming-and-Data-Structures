package Chapter_7;

public class Exer7_22 {
    public static void main(String[] args) {
        String input = args[0];
        int length = input.length();
        char[] chars = new char[length];
        for (int i = 0; i < length; i++){
            chars[i] = input.charAt(i);
        }
        System.out.println("Number of uppercase letters is: "+upperCaseLetters(chars));
    }
    public static int upperCaseLetters(char[] x){
        int length = x.length;
        int count = 0;
        for (int i = 0; i < length; i++){
            if (x[i] >= 'A' && x[i] <= 'Z')
                count++;
        }
        return count;
    }
}
