// class vichle{

//     String brand = "Tata";

//     void start(){
//         System.out.println("Vichle is starting");
//     }

//     void stop(){
//         System.out.println("Vichle is stopping");
//     }
// }

// class car extends  vichle{

//     void drive(){
//         System.out.println("Car is driving");
//     }
// }

// class grandFather{
//     void house(){
//         System.out.println("GrandFather has a house");
//     }
// }
// class father extends  grandFather{
//     void car(){
//         System.out.println("Father has a car");
//     }
// }

// class son extends father{
//     void bike(){
//         System.out.println("Son has a bike");
//     }
// }

class Employee {
    void loggedIn() {
        System.out.println("Employee is logged in");
    }
}

class developer extends Employee {
    void code() {
        System.out.println("Developer is coding");
    }
}

class tester extends Employee {
    void test() {
        System.out.println("Tester is testing");
    }
}

class manager extends Employee {
    void manage() {
        System.out.println("Manager is managing the team");
    }
}

public class oopj {
    public static void main(String[] args) {
        developer dev = new developer();
        dev.loggedIn();
        dev.code();

        tester test = new tester();
        test.loggedIn();
        test.test();

        manager man = new manager();
        man.loggedIn();
        man.manage();
    }
}
