package C3_Method.types;

public class NoParametersReturnValue {
    static int getNumber() {
        return 10;
    }

    public static void main(String[] args) {
        int i = getNumber();
        System.out.print(i);
    }
}
