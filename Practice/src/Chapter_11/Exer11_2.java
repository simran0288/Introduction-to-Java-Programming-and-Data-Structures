package Chapter_11;
import java.util.Date;
import Chapter_10.MyDate;
public class Exer11_2 {
    public static void main(String[] args) {
        Person p1 = new Person("Sim", "chester", 495, "sinf");
        Student s1 = new Student("Freshman", "Sim", "chester", 495, "sinf");
        Employee e1 = new Employee("UofC", 1000,"Sim", "chester", 495, "sinf");
        Faculty f1 = new Faculty("16:00-17:00", 2, "UofC", 1000,"Sim", "chester", 495, "sinf");
        Staff staff1 = new Staff("Assistant Prof", "16:00-17:00", 2, "UofC", 1000,"Sim", "chester", 495, "sinf");
        System.out.println(p1.toString());
        System.out.println(s1.toString());
        System.out.println(e1.toString());
        System.out.println(f1.toString());
        System.out.println(staff1.toString());
    }
}
class Person{
    String name;
    String address;
    int phoneNumber;
    String email;
    public Person(String n, String a, int number, String e) {
        name = n;
        address = a;
        phoneNumber = number;
        email = e;
    }
    public String getName(){
        return name;
    }
    @Override
    public String toString() {
        return "Person{" +
                "name = " + name + " }";
    }
}
class Student extends Person{
    public static final String FRESHMAN = "Freshman";
    public static final String SOPHOMORE = "Sophomore";
    public static final String JUNIOR = "Junior";
    public static final String SENIOR = "Senior";
    final String classStatus;
    public Student(String status , String n, String a, int number, String e){
        super(n, a, number, e);
        classStatus  = status;
    }
    @Override
    public String toString() {
        return "Student{" +
                "name = " + name + " }";
    }
}
class Employee extends Person{
    String office;
    double salary;
    MyDate dateHired;
    public Employee(String o, double s, String n, String a, int number, String e){
        super(n, a, number, e);
        office = o;
        salary = s;
        dateHired = new MyDate();
    }
    @Override
    public String toString() {
        return "Employee{" +
                "name = " + name + " }";
    }
}
class Faculty extends Employee{
    String officeHours;
    int rank;
    public Faculty(String offi, int ran,String o, double s, String n, String a, int number, String e){
        super(o, s,n, a, number, e);
        officeHours = offi;
        rank = ran;
    }
    @Override
    public String toString() {
        return "Faculty{" +
                "name = " + name + " }";
    }
}
class Staff extends Employee{
    String title;
    public Staff(String title1, String offi, int ran,String o, double s, String n, String a, int number, String e ){
        super(o, s,n, a, number, e);
        title = title1;
    }
//    public String toString(){
//        return "Class name = "+getClass()+"\tPerson name = "+getName();
//    }

    @Override
    public String toString() {
        return "Staff{" +
                "name = " + name + " }";
    }
}

