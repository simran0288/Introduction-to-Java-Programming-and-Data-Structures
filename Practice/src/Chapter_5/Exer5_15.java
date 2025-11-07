package Chapter_5;
public class Exer5_15 {
    public static void main(String[] args) {
        int start = (int) ('!');
        int end = (int) ('~');
        int length = 0;
        for (int i = start; i <= end; i++) {
            if (length < 10){
                System.out.print((char)i+" ");
                length++;}
            else{
                System.out.print("\n"+(char)i+" ");
                length = 1;
            }
        }
    }
}
