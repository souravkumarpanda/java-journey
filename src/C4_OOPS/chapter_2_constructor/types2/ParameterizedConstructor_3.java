package C4_OOPS.chapter_2_constructor.types2;

public class ParameterizedConstructor_3 {
    public static void main(String[] args) {
        Chhatra c = new Chhatra("Andy",18,13,"Nothing University");
        System.out.println(c.name);
        System.out.println(c.age);
        System.out.println(c.rollNo);
        System.out.println(c.collegeName);
    }
}

class Chhatra{
    String name;
    int age;
    int rollNo;
    String collegeName;

    Chhatra(String n,int a,int r,String c){
        name =n;
        age=a;
        rollNo=r;
        collegeName=c;
    }
}
