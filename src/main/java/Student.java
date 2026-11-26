public class Student extends Person {
    private String studentId, career;
    public Student(String name, int age, String studentId) { this(name, age, studentId, "Systems Engineering"); }
    public Student(String name, int age, String studentId, String career) {
        super(name, age); this.studentId = studentId; this.career = career;
    }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCareer() { return career; }
    public void setCareer(String career) { this.career = career; }
    @Override public void showInformation() {
        super.showInformation();
        System.out.println("Student ID: " + studentId + "\nCareer: " + career);
    }
}
