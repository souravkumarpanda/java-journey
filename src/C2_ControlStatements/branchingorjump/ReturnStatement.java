package C2_ControlStatements.branchingorjump;

public class ReturnStatement {
    static int add(int a, int b) {
        return a+b;
    }
    public static void main(String[] args) {
        int sum = add(10,20);
        System.out.println(sum);
    }
}
