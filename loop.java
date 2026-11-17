public class loop {

      int id;
      String name;

      loop(){
        System.out.println("Constructor called");
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);  
      }
    //  public  int add (int a, int b){
    //     return a+b;
    //  }

    // public void greet(){
    //     System.out.println("Hello");
    // }

     // public void greet(String name){
    //     System.out.println("Hello "+name);
    // }

    // no parameter no rueturn type
    // public void add(){
        
    //     int a= 10;
    //     int b= 20;
    //     int sum = a+b;
    //     System.out.println(sum);
    // }

    // // no parameter with return type
    // public int addWithReturn(){
    //     int a = 10;
    //     int b =20;
    //     return a+b;
    // }

    // // parameter with return type
    // public int addWithParameter(int a, int b){
    //     return a+b;
    // }

    // // parameter no return type
    // public void addWithParameterNoReturn(int a, int b){
    //     int sum = a+b;
    //     System.out.println(sum);
    // }


    // method overloading

    // static  int add(int a, int b){
    //     return a+b;
    // }

    // static int add(int a, int b, int c){
    //     return a+b+c;
    // }
    public static void main(String[] args) {

        // loop obj = new loop();
        // int result = obj.add(12, 30);
        // System.out.println(result);

        // loop obj = new loop();
        // obj.greet();
        // obj.greet("shivam"); 
        
        // obj.add();
        // int result = obj.addWithReturn();
        // System.out.println(result);

        // int result2 = obj.addWithParameter(30, 90);
        // System.out.println(result2);

        // obj.addWithParameterNoReturn(20, 30);

    //   int result =  add(10,20);
    //   System.out.println(result);
    //   int result1 =  add(10,20, 40);
    //   System.out.println(result1);

   loop obj = new loop();
   System.out.println("Object created"+ obj);

    }
}

