package C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined;

//import C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.school.Student;
//import C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.college.Student;

public class Demo {
    public static void main(String[] args) {
        C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.school.Student st = new C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.school.Student();
        st.print();

        C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.college.Student st1 = new C4_OOPS.chapter_5_packagesandaccessmodifiers.packages.userdefined.college.Student();
        st1.print();
    }
}
