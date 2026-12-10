package C4_OOPS.chapter_7_abstractionandpolymorphism.polymorphism;

interface Payment {
    void pay();
}

class UPI implements Payment {
    public void pay() {
        System.out.println("Payment through UPI");
    }
}

class CreditCard implements Payment {
    public void pay() {
        System.out.println("Payment through Credit Card");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p;
        p = new UPI();
        p.pay();
        p = new CreditCard();
        p.pay();
    }
}
