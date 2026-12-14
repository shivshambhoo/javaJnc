public class demoooo {
    public static void main(String[] args) {
        // int a=9;
        // int b=10;
        // System.out.println(a+b);

        // a=8;
        // b=7;
        // System.out.println(a+b);
        // System.out.println("before function call");
        // sumOfTwoNum(9,10);
        // sumOfTwoNum(30,90 );

        // System.out.println("After function call");


        printHello();

        int c = add(90,80);
        System.out.println(c);

        int number = getNumber();
        System.out.println(number);

        sumOfThreeNum(90,70,80);
    }
    // static void sumOfTwoNum(int a, int b){
    //     System.out.println(a+b);
    // }
    // No Rturn no parameters 
    static void printHello(){
        System.out.println("Hello World !");
    }
    // parameters with return type 
    static int add(int a, int b){
        return  a+b;
    }
    // return type with no parameterss 
    static int getNumber(){
        return 90;
    }
    // no return type with parameters 
    static  void sumOfThreeNum(int a, int b, int c){
        int total = a+b+c;
        System.out.println(total);
    }

}
