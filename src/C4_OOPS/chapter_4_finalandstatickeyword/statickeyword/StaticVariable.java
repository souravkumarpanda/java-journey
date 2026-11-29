package C4_OOPS.chapter_4_finalandstatickeyword.statickeyword;

class Student {
    int rollNo;
    String name;
    static String college = "GIET University";
    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    void display() {
        System.out.println(rollNo + " " + name + " " + college);
    }
}

public class StaticVariable {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(102, "Aman");
        s1.display();
        s2.display();
    }
}
