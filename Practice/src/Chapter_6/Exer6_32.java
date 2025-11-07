package Chapter_6;

public class Exer6_32 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 10000; i++) {
            if (crapsWinOrLoose())
                count++;
        }
        System.out.println("Out of 10,000 times you won "+count+" times.");
    }
    public static int craps(int a , int b){
        if (a + b == 2 || a + b == 3 || a + b == 12){
            return 0;
        }
        else if (a + b == 7 || a + b == 11 ){
            return 1;
        }
        else
            return (a+b);
    }

    public static boolean crapsWinOrLoose() {
        int a = (int) (1 + Math.random() * 6);
        int b = (int) (1 + Math.random() * 6);
        if (craps(a, b) == 0)
            return false;
        else if (craps(a, b) == 1)
            return true;
        else {
            int points = craps(a, b);
            while (a + b != 7 || a + b != points) {
                a = (int) (1 + Math.random() * 6);
                b = (int) (1 + Math.random() * 6);
                if (a + b == 7)
                    return false;
                else if (a + b == points)
                    return true;
            }
        }
        return false;
    }

}
