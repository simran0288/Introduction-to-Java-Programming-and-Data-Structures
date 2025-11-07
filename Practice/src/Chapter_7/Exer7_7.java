package Chapter_7;

public class Exer7_7 {
    public static void main(String[] args){
        int[] countArray = new int[10];
        for (int i = 0; i < 100; i++){
            int randomNum = (int) (Math.random()*10);
            countArray[randomNum] += 1;
        }
        for (int j = 0; j < countArray.length; j++){
            System.out.println(j+"'s count is "+countArray[j]);
        }
    }
}
