// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Objects;

class Student{
    
    int roll ;
    String name ;
    int sem ;
    
    Student(int roll , String name , int sem){
        this.roll = roll ;
        this.name = name ; 
        this.sem = sem ;
    }
    
    // whatever it return will be printed when you print the object 
    public String toString(){
        return this.name ;
    }
    
    public boolean equals(Student ob){
        
        return this.roll == ob.roll ; 
    }
    
    
    public int hashcode(){
        
        return Objects.hash(this.roll) ; 
    }
    
    
    
    
}
class Main {
    public static void main(String[] args) {
       Student s = new Student(1 , "Abhijeet" ,1) ;
       Student s1 = new Student(2 , "Aditi" ,1) ;
       Student s2 = new Student(1 , "Aditya" ,1) ;
       System.out.println(s);
       System.out.println(s1);
       System.out.println(s2);
       System.out.println(s.equals(s1));
       System.out.println(s2.hashCode());
       
       
    }
}
