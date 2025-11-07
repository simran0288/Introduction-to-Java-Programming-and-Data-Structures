package Chapter_5;
public class Exer5_20 {
    public static void main(String[] args) {
        System.out.print("2 ");
        int length = 1;
        for (int i = 2; i <= 1000; i++) {
            int j = i-1;
                while (i % j != 0 && j >= 1) {
                        j--;
                        if (j == 1 ) {
                            if (length < 8){
                                length += 1;
                                System.out.print(i+" ");}
                            else {
                                length = 1;
                                System.out.print("\n"+i+" ");
                        }
                }
            }
        }
    }
}
