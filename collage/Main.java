package collage;

import student.Student;
import teacher.Teacher;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("BOB", 5, "CSE");
        s1.Display();

        Teacher t1 = new Teacher("Alice", "DSA");
        t1.Display();
    } 
}
