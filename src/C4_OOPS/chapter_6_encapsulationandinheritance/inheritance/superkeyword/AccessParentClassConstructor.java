package C4_OOPS.chapter_6_encapsulationandinheritance.inheritance.superkeyword;

class Parent2 {
    Parent2() {
        System.out.println("Parent Constructor");
    }
}

class Child2 extends Parent2 {
    Child2() {
        super();
        System.out.println("Child Constructor");
    }
}

public class AccessParentClassConstructor {
    public static void main(String[] args) {
        Child2 obj = new Child2();
    }
}
