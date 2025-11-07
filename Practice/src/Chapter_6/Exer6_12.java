package Chapter_6;

public class Exer6_12 {
    public static void main(String[] args) {
        printChars('1','Z',10);
        char oi = 'A';
    }
    public static void printChars(char ch1, char ch2, int numberPerLine){
        int length = 0;
        for (int i = ch1; ch1 <= ch2; ch1++){
            if (length < numberPerLine){
                System.out.print(ch1+" ");
                length++;
            }
            else {
                System.out.print("\n"+ch1+" ");
                length = 1;
            }
        }
    }
}
