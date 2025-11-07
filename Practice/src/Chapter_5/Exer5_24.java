package Chapter_5;
public class Exer5_24 {
    public static void main(String[] args) {
        double sum = 0;
        for(int i = 1; i <= 97; i+=2){
            double num = i / ((i + 2)*1.0);
            sum += num;
        }
        System.out.println("Sum = "+sum);
    }
}
//45.124450303050196
