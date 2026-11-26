import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 1 ===");
        Book book1 = new Book();
        book1.title = "Clean Code"; book1.author = "Robert C. Martin"; book1.year = 2008;
        Book book2 = new Book();
        book2.title = "The Pragmatic Programmer"; book2.author = "Andrew Hunt y David Thomas"; book2.year = 1999;
        book1.showInformation(); book2.showInformation();
        System.out.println("=== Ejercicio 2 ===");
        Book[] books = {new Book("Design Patterns", "Erich Gamma et al.", 1994), new Book("Effective Java", "Joshua Bloch", 2018), new Book("Clean Code", "Robert C. Martin", 2008)};
        for (Book book : books) { book.showInformation(); System.out.println("Old book: " + book.isOldBook()); }
        System.out.println("=== Ejercicio 3 ===");
        Teacher teacher = new Teacher("Ana Torres", 35, "Programming");
        Course course = new Course("Object Oriented Programming", teacher);
        course.showInformation();
        System.out.println("=== Ejercicio 4 ===");
        new Car("Toyota", "2.0 Turbo", 200).showInformation();
        System.out.println("=== Ejercicio 5 ===");
        Student student = new Student("Carlos", 20, "SIS001");
        student.setName("Carlos Perez"); student.setStudentId("SIS001"); student.setAge(21); student.setAge(-5);
        student.showInformation();
        System.out.println("=== Ejercicio 6 ===");
        List<Student> students = new ArrayList<>();
        students.add(new Student("Carlos", 20, "SIS001"));
        students.add(new Student("Ana", 21, "SIS002"));
        students.add(new Student("Luis", 19, "SIS003"));
        students.add(new Student("Maria", 22, "SIS004"));
        students.add(new Student("Pedro", 20, "SIS005"));
        showList(students);
        System.out.println("Total: " + students.size());
        System.out.println("First student:"); students.get(0).showInformation();
        students.remove(4); showList(students);
        for (String id : new String[]{"SIS003", "SIS999"}) {
            Student found = findStudentById(students, id);
            System.out.println(found == null ? "Student not found" : "Student found: " + found.getName());
        }
        System.out.println("=== Ejercicio 7 ===");
        for (Student s : students) course.addStudent(s);
        course.showInformation(); course.showStudents();
        course.removeStudent(students.get(3)); course.showStudents();
        System.out.println("=== Ejercicio 8 ===");
        new Student("Carlos", 20, "SIS001", "Systems Engineering").showInformation();
        System.out.println("=== Ejercicio final ===");
        teacher.showInformation(); course.showInformation(); course.showStudents();
        for (Student s : students) s.showInformation();
    }
    public static void showList(List<Student> students) {
        for (Student student : students) student.showInformation();
    }
    public static Student findStudentById(List<Student> students, String id) {
        for (Student student : students) if (student.getStudentId().equals(id)) return student;
        return null;
    }
}
