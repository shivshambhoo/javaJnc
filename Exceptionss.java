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
        
        int [] numerator = {4, 8, 12, 16, 20};
        int [] denominator = {2, 4, 0, 8, 10};

        for(int i=0; i<numerator.length; i++){
            System.out.println(divde(numerator[i], denominator[i]));
        }
    }
    static int divde(int a, int b){
        try{
            return a/b;
        }
        catch(ArithmeticException e){
            System.out.println(e);
            System.out.println(e.toString());
            // System.out.println("ArithmeticException: " + e.getMessage());
            return 0;
        }
        
    }
    
}
