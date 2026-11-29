package C1_Fundamentals.operators;

public class AssignmentOp_3 {
    public static void main(String[] args) {
        int n = 10;
        n += 3;
        System.out.println(n); //13
        n *= 1;
        System.out.println(n); //13
        n -= 3;
        System.out.println(n); //10
        n /= 2;
        System.out.println(n); //5
        n %= 3;
        System.out.println(n); //2
    }
}
