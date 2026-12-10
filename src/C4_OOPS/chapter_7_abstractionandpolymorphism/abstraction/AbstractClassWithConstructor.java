package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction;

abstract class Animal1 {
    Animal1() {
        System.out.println("Animal Constructor");
    }

    abstract void sound();
}

class Cat extends Animal1{
    Cat() {
        System.out.println("Cat constructor");
    }
    @Override
    void sound() {
        System.out.println("Cat sound");
    }
}

public class AbstractClassWithConstructor {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.sound();

    }
}
