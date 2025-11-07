package Chapter_8;
public class Exer8_11 {
    public static void main(String[] args) {
        int number = 17;
        int[][] output = nineHeadsAndTails(number);
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (output[i][j] == 1){
                    System.out.print("T ");}
                else{
                    System.out.print("H ");}
            }
            System.out.println();}
    }
    public static int[][] nineHeadsAndTails(int decimal){
        int[][] output = new int[3][3];
        int quotient = decimal;
        int i = 2, j = 2;
        while (quotient != 0){
            int remainder = quotient % 2;
            quotient = quotient / 2;
            output[i][j] = remainder;
            if (j > 0)
                j--;
            else{
                j = 2;
                i--;}
        }
        return output;
    }
}
