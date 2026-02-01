abstract class Student {
    private int rollNumber;
    private String name;
    private int semester;

    public Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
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

    public void displayDetails() {
        System.out.println("Roll Number: " + getRollNumber());
        System.out.println("Name: " + getName());
        System.out.println("Semester: " + getSemester());
    }
}

class EngineeringStudent extends Student {
    private int marks;

    public EngineeringStudent(int rollNumber, String name, int semester, int marks) {
        super(rollNumber, name, semester);
        this.marks = marks;
    }

    public double calculateGrade() {
        return marks / 10.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new EngineeringStudent(101, "Fida Wani", 3, 85);

        s.displayDetails();
        System.out.println("Grade: " + s.calculateGrade());
    }
}
