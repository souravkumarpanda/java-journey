package C4_OOPS.chapter_4_finalandstatickeyword.finalkeyword;

class Parent {
    final void display() {
        System.out.println("Parent Class Method");
    }
}

class Child extends Parent {
    // Cannot override the final method
      /*
    void display() {
        System.out.println("Child Class Method");
    }
    */
}

public class FinalMethods {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
