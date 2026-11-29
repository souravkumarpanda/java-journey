package C4_OOPS.chapter_6_encapsulationandinheritance.encapsulation;

class Student {
    private String name;
    private int age;
    // Setter Method
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }
    // Getter Method
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Sourav");
        s1.setAge(22);
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
        // Invalid age
        s1.setAge(-10);
        System.out.println(s1.getAge());
    }
}
