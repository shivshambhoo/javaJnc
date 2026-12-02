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


import java.util.*;
public class Main {
    public static void main(String[] args) {

        // if elements known then we can use this way to declare array
        // int arr [] = {1,2,3, 90, 70, 60};

        // if elements are not known then we can use this way to declare array
        // int arr [] = new int [5];

        // arr[0]= 90;
        // arr[1] = 80;
        // arr[2] = 70;
        // arr[3] = 60;
        // arr[4] = 50;

        // System.out.println("Array length: " + arr.length);  // to get the length of array

        // System.out.println("Array elements at 0 index: " + arr[0]); // to get the elements of array
        // System.out.println("Array elements at 1 index: " + arr[1]);
        // System.out.println("Array elements at 2 index: " + arr[2]);
        // System.out.println("Array elements at 3 index: " + arr[3]);
        // System.out.println("Array elements at 4 index: " + arr[4]); 


        // int arr [] = {90, 60, 70, 60, 50, 40, 30,10, 20};
        // System.out.println("Array length: " + arr.length);
        // // traversal 
        // for( int i =0; i<9; i++){
        //     System.out.println(arr[i]);
        // }

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt(); 

        int arr[] = new int[size];

        // taking input from user
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        // printing the array elements
        System.out.print("Array elements are: " );
        for(int i=0; i<size; i++){
            System.out.print(arr[i]+" ");
        }        
    }  
}

