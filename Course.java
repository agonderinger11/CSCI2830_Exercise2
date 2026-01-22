package exercise_2;
import java.util.ArrayList;

public class Course {
    private int id;
    private String name;
    private String title;
    
    private ArrayList<Student> students;
    private int enrollmentNum;

    public Course(Integer id, String name, String title) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.students = new ArrayList<Student>();
        this.enrollmentNum = 0;
    }

    public void add_students(Student student){
        students.add(student);
        enrollmentNum++;
    }

    public ArrayList<Student> getStudents(){
        return students;
    }

    public int getEnrollment(){
        return enrollmentNum;
    }

    public String getName(){
        return name;
    }
}

