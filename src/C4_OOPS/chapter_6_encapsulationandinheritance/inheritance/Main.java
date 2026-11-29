package C4_OOPS.chapter_6_encapsulationandinheritance.inheritance;

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        // Inherited methods
        d1.eat();
        d1.sleep();
        // Child class method
        d1.bark();
    }
}
