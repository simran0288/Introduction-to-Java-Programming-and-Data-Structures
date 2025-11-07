package Chapter_13;

import java.util.Arrays;

public class Exer13_13 {
    public static void main(String[] args) {
        Course course = new Course("Maths");
        course.addStudent("Simran");
        course.addStudent("Ashav");
        Course c2 = course.clone();
        course.addStudent("Tarun");
        System.out.println(course.getCourseName());
        System.out.println(Arrays.toString(course.getStudents()));
        System.out.println(c2.getCourseName());
        System.out.println(Arrays.toString(c2.getStudents()));
    }
}

class Course implements Cloneable{
    private String courseName;
    private String[] students = new String[100];
    private int numberOfStudents;

    // Constructor to initialize course name
    public Course(String courseName) {
        this.courseName = courseName;
        this.numberOfStudents = 0;
    }

    public Course clone(){
        try {
            Course course = (Course) super.clone();
            course.students = this.students.clone();
            return course;

        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    // Method to add a student to the course
    public void addStudent(String student) {
        students[numberOfStudents] = student;
        numberOfStudents++;
    }

    // Method to return the list of students
    public String[] getStudents() {
        return students;
    }

    // Method to get the number of students
    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    // Method to get the course name
    public String getCourseName() {
        return courseName;
    }

    // Method to drop a student (exercise for you to implement)
    public void dropStudent(String student) {
        // This method is left as an exercise (not implemented here)
    }
}
