package C4_OOPS.chapter_4_finalandstatickeyword.statickeyword;

class Outer {
    static int num = 100;
    static class Inner {
        void display() {
            System.out.println(num);
        }
    }
}

public class StaticNestedClass {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner();
        obj.display();
    }
}
