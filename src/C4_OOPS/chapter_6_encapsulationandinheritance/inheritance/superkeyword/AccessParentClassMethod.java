package C4_OOPS.chapter_6_encapsulationandinheritance.inheritance.superkeyword;

class Parent1 {
    void display() {
        System.out.println("Parent Class Method");
    }
}

class Child1 extends Parent1 {
    @Override
    void display() {
        super.display();
        System.out.println("Child Class Method");
    }
}

public class AccessParentClassMethod {
    public static void main(String[] args) {
        Child1 obj = new Child1();
        obj.display();
    }
}
