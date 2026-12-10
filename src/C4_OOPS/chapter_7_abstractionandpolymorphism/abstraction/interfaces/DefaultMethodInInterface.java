package C4_OOPS.chapter_7_abstractionandpolymorphism.abstraction.interfaces;

interface Vehicles {
    default void start() {
        System.out.println("Vehicle Started");
    }
}

class Cars implements Vehicles {

}

public class DefaultMethodInInterface {
    public static void main(String[] args) {
        Cars c1 = new Cars();
        c1.start();
    }
}
