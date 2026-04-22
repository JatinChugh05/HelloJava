class student{

    String name;
    int age;
    int id;

    // methods or functions

    void study(){
        System.out.println("student is studying");
    }

    void play(){
        System.out.println("student is playing");
    }
}



public class OOPS1 {

    public static void main(String[] args){

        // creating an instance of class that is object

        student s1 = new student();
        s1.play();
        s1.study();
    }
}
