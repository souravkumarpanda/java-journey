package C4_OOPS.chapter_1_fundamentals;

class Main{
    String name = "Sourav";
    int age = 22;
}
public class ClassAndObject {
    public static void main(String[] args) {
        Main obj = new Main();
        System.out.println(obj.name + " " + obj.age);
    }
}
