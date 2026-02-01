abstract class Student{
    private int rollNumber;
    private String name;
    private int semester;
    public Student(int rollNumber,String name,int semester){
        this.rollNumber=rollNumber;
        this.name=name;
        this.semester=semester;
    }
    public int getRollNumber(){
        return rollNumber;
    }
    public String getName(){
        return name;
    }
    public int getSemister(){
        return semester;
    }
    
}

public class Main {
    public static void main(String[] args) {
        Student s = new EngineeringStudent(101, "Fida Wani", 4);

        s.showRules();
        System.out.println("Semester: " + s.getSemester());
    }
}
