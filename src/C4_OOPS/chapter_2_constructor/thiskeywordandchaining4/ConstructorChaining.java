package C4_OOPS.chapter_2_constructor.thiskeywordandchaining4;

public class ConstructorChaining {
    public static void main(String[] args) {
        Details s = new Details();
        Details s1 = new Details("Andy");
        Details s2 = new Details("Jerry",18);
        Details s3 = new Details("Tom",19,10);
        Details s4 = new Details("Ogy",16,13,"Nothing University");
        System.out.println(s.name +" "+s.age +" "+s.rollNo +" "+s.collegeName);
        System.out.println(s1.name  +" "+s1.age +" "+s1.rollNo +" "+s1.collegeName);
        System.out.println(s2.name +" "+s2.age  +" "+s2.rollNo +" "+s2.collegeName);
        System.out.println(s3.name  +" "+s3.age +" "+s3.rollNo +" "+s3.collegeName);
        System.out.println(s4.name  +" "+s4.age +" "+s4.rollNo +" "+s4.collegeName);
    }
}

class Details {
    String name;
    int age;
    int rollNo;
    String collegeName;

    Details(){
        this("Unknown",0,0,"Unknown");
    }

    Details(String name){
        this(name,0,0,"Unknown");
    }

    Details(String name, int age){
        this(name,age,0,"Unknown");
    }

    Details(String name, int age, int rollNo){
        this(name,age,rollNo,"Unknown");
    }

    Details(String name, int age, int rollNo, String collegeName){
        this.name =name;
        this.age=age;
        this.rollNo=rollNo;
        this.collegeName=collegeName;
    }
}
