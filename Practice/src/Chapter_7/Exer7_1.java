package Chapter_7;

import java.util.Arrays;
import java.util.Scanner;

public class Exer7_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int length = sc.nextInt();
        System.out.println("Enter the scores of all students: ");
        int[] grades = new int[length];
        for (int i = 0; i < length; i ++)
            grades[i] = sc.nextInt();
        String[] letterGrade = assignGrades(grades);
        for (int j = 0; j < length; j++){
            System.out.println("Student "+(j+1)+" score is "+grades[j]+" and grade is "+letterGrade[j]);
        }
    }
    public static String[] assignGrades(int[] grades) {
        int length = grades.length;
        int[] copy = grades.clone();
        Arrays.sort(copy);
        int best = copy[length-1];
        String grade = "";
        String[] gradeArray = new String[length];
        for (int i = 0; i < length; i++ ){
            int element = grades[i];
            if (element >= best - 10)
                grade = "A";
            else if (element >= best - 20)
                grade = "B";
            else if (element >= best - 30)
                grade = "C";
            else if (element >= best - 40)
                grade = "D";
            else
                grade = "E";
            gradeArray[i] = grade;
        }
        return gradeArray;
    }
}
