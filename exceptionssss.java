import java.io.FileReader;
// import java.io.FileNotFoundException;
class myExcetion extends Throwable{

    myExcetion(String messgae){
        super(messgae);
    }  
}
public class exceptionssss {
    public static void main(String[] args) {

        // FileReader file = new FileReader("data.txt");
        // System.out.println("File opened successfully");

        int a = 9;
        // int b = 0;
        int b = 4;
        try {
            if(b==3){
                throw new myExcetion("this is a custom exception handling");
            }
            System.out.println(a / b);
            System.out.println("End of the program");
        }
        
        catch(myExcetion e){
            System.out.println(e.getMessage());

        }finally {
            System.out.println("Finally block executed");

        }




        // int age=16;

        // if(age<18){
        // throw new ArithmeticException("Age is less than 18");
        // }
        // System.out.println("End of the program");

        // try{
        // level1();
        // }catch(Exception e){
        // e.printStackTrace();
        // }
        // System.out.println("End of the program");

        // Student st = new Student();
        // System.out.println(st);

        // int numerator[] = { 2, 4, 8, 8, 10 };
        // int denominator[] = { 2, 4, 0, 8, 10 };

        // for (int i = 0; i < numerator.length; i++) {
        // System.out.println(divide(numerator[i], denominator[i]));
        // }
        // int a = 9;
        // int b = 0;
        // try {
        // System.out.println(a / b);
        // System.out.println("End of the program");
        // } catch (ArithmeticException e) {
        // System.out.println(e.getMessage());
        // System.out.println(e);
        // e.printStackTrace();
        // }

    }
    // public static int divide(int a, int b) {

    // int arr[] = { 1, 2, 3 };

    // try{
    // return a / b;
    // }
    // catch(ArithmeticException e){
    // System.out.println(e.getMessage());
    // return 0;
    // }
    // catch(ArrayIndexOutOfBoundsException e){
    // System.out.println(e.getMessage());
    // return 0;
    // }
    // catch(Exception e){
    // System.out.println(e.getMessage());
    // return 0;
    // }
    // }

    // public static void level1() {
    // level2();
    // }
    // public static void level2(){
    // level3();
    // }
    // public static void level3() {
    // int arr[] = { 1, 2, 3 };
    // arr[5] = 90;
    // }
}
