package C3_Method;

public class RecursiveMethod {
    static int factorial(int n){
        if(n==1){
            return 1;
        }
        return n * factorial(n-1);
    }

    public static void main(String[] args) {
        int sum = factorial(10);
        System.out.print(sum);
    }
}
