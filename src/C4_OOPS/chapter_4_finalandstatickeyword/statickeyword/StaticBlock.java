package C4_OOPS.chapter_4_finalandstatickeyword.statickeyword;

class StaticBlock {
    static int num;
    static {
        num = 100;
        System.out.println("Static Block Executed");
    }

    public static void main(String[] args) {
        System.out.println("Main Method Executed");
        System.out.println(num);
    }
}
