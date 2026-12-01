package animal;

public interface Animal {

     static final int maxAge = 30;

    public abstract void sleep();
    public abstract void eat();

    default void run() {
        System.out.println("Animal interface ");
    }

    static void add(int a, int b){
        System.out.println(a + b);
    }
        public static void main(String[] args) {

        Cat cat = new Cat();

        cat.sleep();
        cat.eat();

        Dog dog = new Dog();
        dog.sleep();
        dog.eat();

        cat.run();
        dog.run();

        Animal.add(80, 90);
        System.out.println(Animal.maxAge);
    }

}
