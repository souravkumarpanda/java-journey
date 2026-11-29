package C4_OOPS.chapter_2_constructor.types2;

public class PrivateConstructor_5 {
    public static void main(String[] args){
        Private.displayMessage();
    }
}

class Private{
    private  Private(){
        System.out.println("Private constructor called");
    }
    public static void displayMessage(){
        System.out.println("Hello from Private class!");
    }
}
