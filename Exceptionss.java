// class demo{

//     @Override 
//     public String toString() {
//         return "This is a demo class";
//     }


// }

public class Exceptionss{

    public static void main(String[] args) {
        // demo obj = new demo();
        // System.out.println(obj);

       try{
        level1();
       }catch(Exception e){
        // System.out.println(e);
        e.printStackTrace();

       }

    level1();   
        
        // int [] numerator = {4, 8, 12, 16, 20};
        // int [] denominator = {2, 4, 0, 8, 10};

        // for(int i=0; i<numerator.length; i++){
        //     System.out.println(divde(numerator[i], denominator[i]));
        // }
    }
    // static int divde(int a, int b){
    //     try{
    //         return a/b;
    //     }
    //     catch(ArithmeticException e){
    //         // System.out.println(e);
    //         // System.out.println(e.toString());
    //         // System.out.println("ArithmeticException: " + e.getMessage());
    //         e.printStackTrace();
    //         return 0;
    //     }   
    // }

       static void level1(){
            level2();
        }
        static void level2(){
            level3();
        }
        static void level3(){
            int arr[] = {1, 2, 3};
            arr[5] = 90; 
        }
    
}
