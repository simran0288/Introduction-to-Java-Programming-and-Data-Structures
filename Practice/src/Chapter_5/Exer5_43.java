package Chapter_5;
public class Exer5_43 {
    public static void main(String[] args) {
        int noOfCombi = 0;
        for (int i = 1; i <= 7; i++){
            for (int j = i; j <= 7; j++){
                if (i != j){
                    System.out.println(i + " " + j);
                    noOfCombi += 1;

                }
            }
        }
        System.out.println("Total number of all combination is: "+noOfCombi);
    }
}
