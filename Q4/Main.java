abstract class Student {
    private int rollNumber;
    private String name;
    private int semester;

    final int MAX_SEMESTER = 8;

    public Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;

        if (semester <= MAX_SEMESTER) {
            this.semester = semester;
        } else {
            this.semester = MAX_SEMESTER;
        }
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getSemester() {
        return semester;
    }

    abstract double calculateGrade();

    final void showRules() {
        System.out.println("Maximum semester allowed: " + MAX_SEMESTER);
        System.out.println("Students must follow university rules.");
    }
}

class EngineeringStudent extends Student {

    public EngineeringStudent(int rollNumber, String name, int semester) {
        super(rollNumber, name, semester);
    }

    public double calculateGrade() {
        return 8.5;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new EngineeringStudent(101, "Fida Wani", 4);

        s.showRules();
        System.out.println("Semester: " + s.getSemester());
    }
}
