package C4_OOPS.chapter_2_constructor.types2;

public class CopyConstructor_4 {
    public static void main(String[] args) {
        ChhatraDetails c1 = new ChhatraDetails("Andy", 18, 13, "Nothing University");
        // Copy constructor
        ChhatraDetails c2 = new ChhatraDetails(c1);
        System.out.println(c2.name);
        System.out.println(c2.age);
        System.out.println(c2.rollNo);
        System.out.println(c2.collegeName);
    }
}

class ChhatraDetails {
    String name;
    int age;
    int rollNo;
    String collegeName;

    // Parameterized constructor
    ChhatraDetails(String n, int a, int r, String c) {
        name = n;
        age = a;
        rollNo = r;
        collegeName = c;
    }

    // Copy constructor
    ChhatraDetails(ChhatraDetails obj) {
        name = obj.name;
        age = obj.age;
        rollNo = obj.rollNo;
        collegeName = obj.collegeName;
    }
}
