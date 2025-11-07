    package Chapter_7;

    import java.util.Arrays;
    import java.util.Scanner;

    public class Exer7_3 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the integers between 1 and 100(Enter 0 to stop): ");
            int[] arrays = new int[120];
            int[] count = new int[120];
            int number = sc.nextInt();
            int i = 0;
            while (number != 0)   {
                int index = getIndex(arrays, number);
                if (index != -1){
                    count[index] += 1;
                }
                else{
                    arrays[i] = number;
                    count[i] = 1;
                    i++;}
                number = sc.nextInt();
            }
            int[] copy = arrays.clone();
            Arrays.sort(copy);
            for (int j = 0; j < 120; j ++){
                int no = getIndex(arrays, copy[j]);
                if (copy[j] != 0){
                System.out.println(copy[j]+" occurs "+count[no]+" times");}
            }


        }
        public static int getIndex(int[] arrays, int number) {
                for (int j = 0; j < arrays.length; j++){
                    if (arrays[j] == number){
                        return j;}
                }
            return -1;
        }

    }
