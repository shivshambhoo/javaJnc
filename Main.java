// abstract class vehicle {

//     abstract void start();

//     void stop() {
//         System.out.println("Vehicle stopped");
//     }
// }

// class Bike extends vehicle {
//     void start() {
//         System.out.println("Bike started");
//     }
// }

// class Car extends vehicle {
//     void start() {
//         System.out.println("Car started");
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         // vehicle bike =  new Bike();
//         // bike.start();
//         // bike.stop();

//         // vehicle car = new Car();
//         // car.start();
//         // car.stop();
    
//     }  
// }


public class Main {
    public static void main(String[] args) {
        // int arr [] = {1,2,3, 90, 70, 60};

        // int arr [] = new int [5];
        // arr[0]= 90;
        // arr[1] = 80;
        // arr[2] = 70;
        // arr[3] = 60;
        // arr[4] = 50;

        // System.out.println("Array length: " + arr.length);
        // System.out.println("Array elements at 0 index: " + arr[0]);
        // System.out.println("Array elements at 1 index: " + arr[1]);
        // System.out.println("Array elements at 2 index: " + arr[2]);
        // System.out.println("Array elements at 3 index: " + arr[3]);
        // System.out.println("Array elements at 4 index: " + arr[4]); 


        int arr [] = {90, 60, 70, 60, 50, 40, 30,10, 20};
        System.out.println("Array length: " + arr.length);
        // traversal 
        for( int i =0; i<9; i++){
            System.out.println(arr[i]);
        }
        
    }  
}

