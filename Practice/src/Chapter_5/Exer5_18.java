package Chapter_5;
public class Exer5_18 {
    public static void main(String[] args) {
        System.out.println("Pattern A");
        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Pattern B");
        int first;
        for (int i = 6; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Pattern C");
        for (int i = 1; i <= 6 ; i++) {
            for (int j = 1; j <= 6 -1 + i; j++) {
                int space2 = 6 - i - j;
                if (space2 > -1)
                    System.out.print("  ");}
            first = i;
            for (int l = 1; l < 2*i; l++) {
                if (l > i ){
                    first++;}
                else {
                    System.out.print(first + " ");
                    first--;
                }

            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Pattern D");
        first = 6;
        for (int i = 6; i >= 1 ; i--) {
            for (int j = 1; j <= 6 -1 + i; j++) {
                int space2 = 6 - i - j;
                if (space2 > -1)
                    System.out.print("  ");}
            first = 1;
            for (int l = 1; l < 2*i; l++) {
                if (l > i  ){
                    first--;}
                else {
                    System.out.print(first + " ");
                    first++;
                }

            }
            System.out.println();
        }
    }
}
