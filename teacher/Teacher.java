package teacher;

public class Teacher {

    String name;
    String subject;

    public Teacher(String name, String subj){
        this.name = name;
        this.subject = subj;
    }

    public void Display(){
        System.out.println("Teacher Info");
        System.out.println("Name: "+ name);
        System.out.println("Subj: "+ subject);
    }
    
}
