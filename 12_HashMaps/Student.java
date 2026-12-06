import java.util.ArrayList;

public class Student {
    private String id;
    private String name;
    private ArrayList<Integer> grades = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public String toString() {
        return "Id: " + id + ", name: " + name + ", grades: " + grades;
    }
}
