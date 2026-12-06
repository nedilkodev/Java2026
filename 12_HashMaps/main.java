public class main {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();

        Student s1 = new Student("8176", "Fedya");
        s1.addGrade(12);
        s1.addGrade(9);

        Student s2 = new Student("9812", "Olena");
        s2.addGrade(2);
        s2.addGrade(7);
        s2.addGrade(9);

        gradeBook.addStudent(s1);
        gradeBook.addStudent(s2);

        System.out.println("All students: ");
        gradeBook.printAll();

        System.out.println("Student with Id 8176: ");
        System.out.println(gradeBook.findStudent("8176"));

        System.out.println("Remove student with Id 9812");
        gradeBook.removeStudent("9812");
        System.out.println(gradeBook.findStudent("9812"));
        gradeBook.printAll();
    }
}