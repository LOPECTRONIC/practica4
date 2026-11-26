public class Teacher extends Person {
    private String specialty;
    public Teacher(String name, String specialty) { this(name, 0, specialty); }
    public Teacher(String name, int age, String specialty) { super(name, age); this.specialty = specialty; }
    public String getSpecialty() { return specialty; }
    @Override public void showInformation() { super.showInformation(); System.out.println("Specialty: " + specialty); }
}
