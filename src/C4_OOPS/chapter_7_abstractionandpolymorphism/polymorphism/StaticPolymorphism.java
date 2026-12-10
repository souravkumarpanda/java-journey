package C4_OOPS.chapter_7_abstractionandpolymorphism.polymorphism;

class Calculator {
    // Method with two integer parameters
    int add(int a, int b) {
        return a + b;
    }
    // Method with three integer parameters
    int add(int a, int b, int c) {
        return a + b + c;
    }
    // Method with two double parameters
    double add(double a, double b) {
        return a + b;
    }
}

public class StaticPolymorphism {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
        System.out.println(obj.add(10.5, 20.5));
    }
}
