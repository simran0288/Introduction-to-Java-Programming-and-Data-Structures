package Chapter_5;
public class Exer5_40 {
    public static void main(String[] args) {
        int headsCount = 0;
        int tailsCount = 0;
        for (int i = 1; i <=1000000; i++){
            int result = (int) (Math.random()*2);
            if (result == 0)
                tailsCount += 1;
            else
                headsCount += 1;
        }
        System.out.println("Tails "+tailsCount+" Heads "+headsCount);
    }
}
