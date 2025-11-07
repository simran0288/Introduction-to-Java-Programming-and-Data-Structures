package Chapter_9;

import java.util.Random;

public class Exer9_4 {
    public static void main(String[] args) {
        Random object1 = new Random();
        object1.setSeed(1000);
        for (int i = 0; i < 50; i++){
            System.out.print(object1.nextInt(100)+ " ");
        }
    }
}
