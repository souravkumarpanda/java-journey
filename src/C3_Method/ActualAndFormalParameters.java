package C3_Method;

public class ActualAndFormalParameters {
    static void add(int a, int b) { // a and b are formal parameters
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        add(x,y); // x and y are actual parameters
        add(5,15); // 5 and 15 are actual parameters
    }
}
