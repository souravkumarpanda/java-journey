package C4_OOPS.chapter_2_constructor.basics1;

public class DefaultValues_1 {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.name + " " + s.age + " " + s.rollNo + " " + s.collegeName);
//        Output null 0 0 null - default values
//        int x;
//        System.out.println(x); - Variable 'x' might not have been initialized
//        Because local variable has no default values only instance variable has default values.
//        For int - 0, float - 0.0, string - null, boolean - false
    }
}

class Student{
    String name;
    int age;
    int rollNo;
    String collegeName;
}
