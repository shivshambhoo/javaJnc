abstract class vehicle {

    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Bike extends vehicle {
    void start() {
        System.out.println("Bike started");
    }
}

class Car extends vehicle {
    void start() {
        System.out.println("Car started");
    }
}

public class Main {
    public static void main(String[] args) {

        vehicle bike =  new Bike();
        bike.start();
        bike.stop();

        vehicle car = new Car();
        car.start();
        car.stop();
    
    }  
}
