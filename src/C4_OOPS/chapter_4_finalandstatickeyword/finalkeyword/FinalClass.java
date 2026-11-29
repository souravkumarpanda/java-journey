package C4_OOPS.chapter_4_finalandstatickeyword.finalkeyword;

final class ParentC {
    void display() {
        System.out.println("Parent Class");
    }
}

/*
    class Child extends Parent {

    }
*/ // Compilation Error: Cannot inherit from final class

public class FinalClass {
    public static void main(String[] args) {
        ParentC obj = new ParentC();
        obj.display();
    }
}
