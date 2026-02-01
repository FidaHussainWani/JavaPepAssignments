class Student {
    private int rollNumber;
    private String name;
    private int semester;

    static String universityName;

    static {
        universityName = "Lovely Professional University";
    }

    public Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
    }

    public static void displayUniversityName() {
        System.out.println("University Name: " + universityName);
    }

    public void displayStudent() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Fida Wani", 3);
        Student s2 = new Student(2, "Ilyas Wani", 5);

        Student.displayUniversityName();

        s1.displayStudent();
        s2.displayStudent();

        Student.universityName = "LPU";

        Student.displayUniversityName();
    }
}

