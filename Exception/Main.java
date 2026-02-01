
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Objects;
import java.util.Scanner;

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
      Scanner sc = new Scanner(System.in) ; 
      int x = sc.nextInt() ;
      int y = sc.nextInt() ; 
      
      try {
           int ans = x/y ;
            System.out.println(ans); 
      }
      catch(Exception e){
          System.out.println(e) ;
      }
      finally {
          System.out.println("Finally block always runs after try catch") ; 
      }
      
     
      
     
      
      System.out.println("other code"); 
      
      
       
       
    }
}
