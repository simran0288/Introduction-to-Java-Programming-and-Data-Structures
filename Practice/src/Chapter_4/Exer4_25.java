package Chapter_4;
public class Exer4_25 {
    public static void main(String[] args) {
        String plate = "";
        char one = (char) (65 + (int) (Math.random()*26));
        plate = plate + one;
        char two = (char) (65 + (int) (Math.random()*26));
        plate = plate + two;
        char three = (char) (65 + (int) (Math.random()*26));
        plate = plate + three;
        int four = (int) (Math.random()*10);
        plate = plate + four;
        int five = (int) (Math.random()*10);
        plate = plate + five;
        int six = (int) (Math.random()*10);
        plate = plate + six;
        int seven = (int) (Math.random()*10);
        plate = plate + seven;
        System.out.println(plate);
    }
}
