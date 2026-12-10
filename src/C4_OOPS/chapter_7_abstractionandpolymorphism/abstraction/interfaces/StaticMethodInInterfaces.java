package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction.interfaces;

interface Vehicle1 {
    static void display() {
        System.out.println("Vehicle Interface");
    }
}

public class StaticMethodInInterfaces {
    public static void main(String[] args) {
        Vehicle1.display();
    }
}
