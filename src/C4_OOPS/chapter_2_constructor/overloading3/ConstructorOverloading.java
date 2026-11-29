package C4_OOPS.chapter_2_constructor.overloading3;

public class ConstructorOverloading {
    public static void main(String[] args) {
        Bidyarthi b = new Bidyarthi("Andy",18,13,"Nothing University");
        System.out.println(b.name);
        System.out.println(b.age);
        System.out.println(b.rollNo);
        System.out.println(b.collegeName);
        Bidyarthi bv = new Bidyarthi();
        System.out.println(bv.name);
        System.out.println(bv.age);
        System.out.println(bv.rollNo);
        System.out.println(bv.collegeName);
    }
}

class Bidyarthi {
    String name;
    int age;
    int rollNo;
    String collegeName;

    Bidyarthi(){
//        Default Constructor
    }

// Parameterized Constructor
    Bidyarthi(String n, int a, int r, String c){
        name =n;
        age=a;
        rollNo=r;
        collegeName=c;
    }
}
