package teacher;
// private access modifiers --->
class Bank{
    private int pin = 123;
    void setPin(int pin){
        this.pin =pin;
    }
    int getPin(){
        // return this.pin;
        return pin;
    }
    // void showPin(){
    //     System.out.println("Your Pin: "+ pin);
    // }
}
public class Teacher {
    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.setPin(444);
        System.out.println(b1.getPin());
        // b1.pin=908;
        // System.out.println(b1.pin);
        // b1.showPin();
    }

    // String name;
    // String subject;

    // public Teacher(String name, String subj){
    //     this.name = name;
    //     this.subject = subj;
    // }

    // public void Display(){
    //     System.out.println("Teacher Info");
    //     System.out.println("Name: "+ name);
    //     System.out.println("Subj: "+ subject);
    // }
    
}
