package C4_OOPS.chapter_6_encapsulationandinheritance.inheritance.superkeyword;

class Parent {
    String name = "Parent";
}

class Child extends Parent {
    String name = "Child";
    void display() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class AccessParentClassVariable {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
