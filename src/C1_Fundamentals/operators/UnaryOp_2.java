package C1_Fundamentals.operators;

public class UnaryOp_2 {
    public static void main(String[] args) {
        int a = 10, c = 10;
        int b = 10, d = 10;
        System.out.println("Post-increment: " + (a++)); //10
        System.out.println("Pre-increment: " + (++c)); //11
        System.out.println("Post-decrement: " + (b--)); //10
        System.out.println("Pre-decrement: " + (--d)); //9
    }
}
