package C4_OOPS.chapter_2_constructor.basics1;

class Cons{
    String name;
    int age;
    Cons(String n, int a) { // Constructor created
        name = n;
        age = a;
    }
}
public class Constructor {
    public static void main(String[] args) {
        Cons obj = new Cons("Agastya",30); // Constructor Call
        System.out.println(obj.name + " " + obj.age);
    }
}
