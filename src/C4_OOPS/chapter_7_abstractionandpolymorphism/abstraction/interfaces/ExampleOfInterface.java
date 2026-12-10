package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction.interfaces;

interface Vehicle {
    void start();
    void stop();
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car Started");
    }

    @Override
    public void stop() {
        System.out.println("Car Stopped");
    }
}

public class ExampleOfInterface {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
        c1.stop();
    }
}
