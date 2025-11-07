package Chapter_10;

import java.util.Arrays;

public class Exer10_9 {
    public static void main(String[] args) {
        Course obj1 = new Course("Science");
        obj1.addStudent("Sim");
        System.out.println(Arrays.toString(obj1.getStudents()));
        Course obj2 = new Course("Math");
        obj1.addStudent("tarun");
        System.out.println(Arrays.toString(obj1.getStudents()));

    }
}
class Course {
    private String courseName;
    private String[] students = new String[100];
    private int numberOfStudents;

    public Course(String courseName) {
        this.courseName = courseName;
    }
    public void addStudent(String student) {
        if (numberOfStudents < students.length){
            students[numberOfStudents] = student;
        }
        else{
            String[] newArray = new String[students.length * 2];
            for (int i = 0; i < students.length; i++){
                newArray[i] = students[i];
            }
            newArray[numberOfStudents] = student;
            this.students = newArray;
        }
        numberOfStudents++;
    }

    public String[] getStudents() {
        String[] array = new String[numberOfStudents];
        array = Arrays.copyOfRange(students, 0, numberOfStudents);
        return array;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public String getCourseName() {
        return courseName;
    }

    public void dropStudent(String student) {
        int oldSize = numberOfStudents;
        boolean found = false;
        for (int i = 0; i < oldSize && !found ; i++) {
            if (students[i].equals(student)) {
                found = true;
            }
        }
        if (found) {
            String[] newArray = new String[oldSize - 1];
            int index = 0;
            for (int i = 0; i < oldSize; i++) {
                if (!students[i].equals(student)) {
                    newArray[index] = students[i];
                    index++;
                }
            }
            numberOfStudents--;
            this.students = newArray;

        }
    }
    void clear(){
        this.students = new String[100];
        numberOfStudents = 0;
    }
}

