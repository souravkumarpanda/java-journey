package C4_OOPS.chapter_4_finalandstatickeyword.statickeyword;

class Calculator {
    static int add(int a, int b) {
        return a + b;
    }
}

public class StaticMethod {
    public static void main(String[] args) {
        int result = Calculator.add(10, 20);
        System.out.println(result);
    }
}
