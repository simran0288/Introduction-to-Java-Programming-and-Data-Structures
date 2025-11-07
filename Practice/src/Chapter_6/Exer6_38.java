package Chapter_6;

public class Exer6_38 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 100; i++) {
            if (count < 50){
                System.out.print(randomChar(65,90)+ " ");
                count++;
            }
            else{
                System.out.print("\n"+randomChar(65,90)+" ");
                count = 1;
            }
        }
        System.out.println();
        int count2 = 0;
        for (int i = 0; i < 100; i++) {
            if (count2 < 50){
                System.out.print(randomChar(48 , 57)+ " ");
                count2++;
            }
            else{
                System.out.print("\n"+randomChar(48 , 57)+" ");
                count2 = 1;
            }
        }
    }
    public static char randomChar(int startIndex, int endIndex) {
        return (char) ((int) (startIndex + Math.random() * (endIndex - startIndex + 1)));
    }
}
