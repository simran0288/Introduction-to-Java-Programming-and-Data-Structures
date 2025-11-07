package Chapter_6;

public class Exer6_30 {
    public static void main(String[] args) {
        if (crapsWinOrLoose())
            System.out.println("You win!");
        else
            System.out.println("You loose!");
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
        System.out.println("You rolled " + a + " + " + b +" = "+ (a + b));
        if (craps(a, b) == 0)
            return false;
        else if (craps(a, b) == 1)
            return true;
        else {
            int points = craps(a, b);
            while (a + b != 7 || a + b != points) {
                a = (int) (1 + Math.random() * 6);
                b = (int) (1 + Math.random() * 6);
                System.out.println("You rolled " + a + " + " + b +" = "+ (a + b));
                if (a + b == 7)
                    return false;
                else if (a + b == points)
                    return true;
            }
        }
        return false;
    }

}
