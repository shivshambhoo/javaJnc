package student;

public class Student {

    String name;
    int rollNo;
    String branch;

    public Student(String name, int roll, String branch){
        this.name= name;
        this.rollNo= roll;
        this.branch = branch;
    }
    public void Display(){
        System.out.println("Students Details");
        System.out.println("Name: "+ name);
        System.out.println("RollNo: "+ rollNo);
        System.out.println("Branch: "+ branch);
    }
    
}
