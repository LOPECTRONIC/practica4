import java.util.ArrayList;
import java.util.List;
public class Course {
    private final String name;
    private final Teacher teacher;
    private final List<Student> students = new ArrayList<>();
    public Course(String name, Teacher teacher) { this.name = name; this.teacher = teacher; }
    public void addStudent(Student student) { if (!students.contains(student)) students.add(student); }
    public void removeStudent(Student student) { students.remove(student); }
    public void showStudents() {
        System.out.println("Students enrolled:");
        for (Student student : students) System.out.println(student.getStudentId() + " - " + student.getName());
    }
    public void showInformation() {
        System.out.println("Course: " + name + "\nTeacher: " + teacher.getName() + "\nSpecialty: " + teacher.getSpecialty());
    }
}
