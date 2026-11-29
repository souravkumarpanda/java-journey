package C1_Fundamentals.operators;

public class BitWiseOp_7 {
    public static void main(String[] args) {
        int d = 0b1010;
        int e = 0b1100;
        System.out.println(d & e); //8
        System.out.println(d | e); //14
        System.out.println(d ^ e); //6
        System.out.println(-d); //-10
        System.out.println(d << 2); //40
        System.out.println(e >> 1); //6
        System.out.println(e >>> 1); //6
    }
}
