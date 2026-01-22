package exercise_2;

public class Student {
    private int id;
    private String name;
    private static int allStudentsCount;

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;

        allStudentsCount++;
    }
	
    public String toString() {
        return name;
    }

    public static int getAllStudentCount(){
        return allStudentsCount;
    }
}
