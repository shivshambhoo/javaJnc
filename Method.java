class Student {
    String name;
    String Course;
    int rollNo;
    Student() {
        name = "ritik";
        Course = "data science";
        rollNo = 2;
    }
    Student(String name) {
        this.name = name;
    }
    Student(String name, int rollNo) { // parametarized constructor
        this.name = name;
        this.rollNo = rollNo;
    }
    Student(String name, String Course, int rollNo) {
        this.name = name;
        this.Course = Course;
        this.rollNo = rollNo;
    }
    // Student() { // non paramatrized constructor
    // name = "Zainab";
    // rollNo = 1;
    // }
    void display() { // method
        System.out.println(name);
        System.out.println(rollNo);
        System.out.println(Course);
    }
}
public class Method {
    public static void main(String[] args) {
        Student s3 = new Student();
        s3.display();
        Student s1 = new Student("Sajal", 5);
        s1.display();
        Student s2 = new Student("Vishal", "B.Tech CSE", 5);
        s2.display();
        Student s4 = new Student("Zianab");
        s4.display();
    }
}
