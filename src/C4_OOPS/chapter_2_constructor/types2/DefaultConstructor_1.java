package C4_OOPS.chapter_2_constructor.types2;

class Def{
    int x;
    int y;
}
public class DefaultConstructor_1 {
    public static void main(String[] args) {
        Def objX = new Def();
        System.out.println(objX.x + " " + objX.y);
    }
}
