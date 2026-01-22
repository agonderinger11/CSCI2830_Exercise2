package exercise_2;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Course c = new Course(0, "CSCI 2830", "OO Software Engineering Fundamentals");
        for (Integer i = 0; i < 10; i++) {
            Student s = new Student(i,"Student"+i.toString());
            c.add_students(s);
        }

        System.out.println(c.getName() + " roster:");
        ArrayList<Student> students = c.getStudents();
        for (Student student: students){
            System.out.println(student.toString());
        }

        System.out.println("---------------------");

        Course c2 = new Course(0, "CSCI 3830", "ADV Java Programming");
        for (Integer i = 0; i < 15; i++) {
            Student s = new Student(i,"Student"+i.toString());
            c2.add_students(s);
        }

        System.out.println(c2.getName() + " roster:");
        ArrayList<Student> students2 = c2.getStudents();
        for (Student student2: students2){
            System.out.println(student2.toString());
        }

        System.out.println("Students in " + c.getName()+": " + c.getEnrollment());
        System.out.println("Students in " + c2.getName()+": " + c2.getEnrollment());
        System.out.println("Total number of students: " + Student.getAllStudentCount());


    }
}
