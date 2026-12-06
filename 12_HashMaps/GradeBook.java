import java.util.HashMap;

public class GradeBook {
    private HashMap<String, Student> students = new HashMap<>();

    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }

    public void removeStudent(String id) {
        students.remove(id);
    }

    public Student findStudent(String id) {
        return students.get(id);
    }

    public void printAll() {
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }
}
