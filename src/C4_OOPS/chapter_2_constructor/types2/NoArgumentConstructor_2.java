package C4_OOPS.chapter_2_constructor.types2;

public class NoArgumentConstructor_2 {
    int num1;
    int num2;
    NoArgumentConstructor_2(){
        num1 = -1;
        num2 = -1;
    }

    public static void main(String[] args) {
        NoArgumentConstructor_2 obj = new NoArgumentConstructor_2();
        System.out.println("num1 : " + obj.num1);
        System.out.println("num2 : " + obj.num2);
    }
}
