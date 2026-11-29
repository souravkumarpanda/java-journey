package C4_OOPS.chapter_5_packagesandaccessmodifiers.accessmodifiers.privateam;

class Student {
    private int age = 22;
    private void display() {
        System.out.println(age);
    }

    void show() {
        display();
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        // System.out.println(s1.age); Compilation Error: age is private
        // s1.display(); Compilation Error: display() is private
        s1.show();
    }
}
