package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction;

abstract class Animal3 {
    abstract void sound();
}

class Monkey extends Animal3 {
    @Override
    void sound() {
        System.out.println("Monkey's Sound");
    }
}

public class ReferenceOfAnAbstractClass {
    public static void main(String[] args) {
        Monkey m = new Monkey();
        m.sound();
    }
}
