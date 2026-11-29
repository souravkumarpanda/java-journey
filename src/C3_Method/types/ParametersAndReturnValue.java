package C3_Method.types;

public class ParametersAndReturnValue {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int sum = add(1, 2);
        System.out.print(sum);
    }
}
