package C4_OOPS.chapter_7_abstractionandpolymorphism.polymorphism;

class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a button");
    }
}

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        Vehicle v;
        v = new Car();
        v.start();
        v = new Bike();
        v.start();
    }
}
