package Chapter_5;
public class Exer5_27 {
    public static void main(String[] args) {
        int length = 0;
        int sum = 0;
        for (int i = 101; i <= 2100; i++) {
            if ((i % 4 == 0 || i % 400 == 0) && i % 100 != 0 ) {
                if (length < 10){
                    sum += i;
                    length++;
                    System.out.print(i+" ");
                }
                else{
                    sum += i;
                    length = 1;
                    System.out.print("\n"+i+" ");
                }
            }
        }
        System.out.println("\nTotal number of leap years: "+sum);
    }
}
