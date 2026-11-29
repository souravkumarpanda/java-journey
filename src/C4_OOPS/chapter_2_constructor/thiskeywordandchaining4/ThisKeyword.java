package C4_OOPS.chapter_2_constructor.thiskeywordandchaining4;

public class ThisKeyword {
    public static void main(String[] args) {
        Student s = new Student("Andy", 18, 13);
        System.out.println(s.name);
        System.out.println(s.age);
        System.out.println(s.rollNo);
    }
}

class Student {
    String name;
    int age;
    int rollNo;

    Student(String name, int age, int rollNo) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }
}
