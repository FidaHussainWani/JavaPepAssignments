class Student{
    private int rollNumber;
    private String name;
    private int semester;
    public int getRollNumber(){
return rollNumber;
    }
    public void setRollNumber(int rollNumber){
this.rollNumber=rollNumber;
    }
    public String getName(){
return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getSemester(){
        return semester;
    }
    public void setSemister(int semester){
        if(semester>0)this.semester=semester;
        else{System.out.println("Semister can not be negative");}
    }

}
class Main{
    public static void main(String args[]){
    Student s= new Student();
    s.setRollNumber(50);
    s.setName("Fida Wani");
    s.setSemister(-3);
    System.out.println("Roll Number: "+ s.getRollNumber());
    System.out.println("Name: "+ s.getName());
    System.out.println("Semister: "+ s.getSemester());
    }
}