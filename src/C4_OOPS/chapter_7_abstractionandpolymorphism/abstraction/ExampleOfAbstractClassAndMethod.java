package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction;

abstract class Animal {
    abstract void sleep();
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    @Override
    void sleep() {
        System.out.println("Dog is sleeping");
    }
}

public class ExampleOfAbstractClassAndMethod {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sleep();
        d.eat();
    }
}
