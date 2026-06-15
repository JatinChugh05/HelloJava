// Constructor do not participate in Inheritance however they do get executed when we create instance of child
// class because of super() call present in child class Constructor

class Telusko1{

    // Default constructor call
    Telusko1(){
        System.out.println("Telusko1 0 param constructor");
    }
}

class Alien1 extends Telusko1{

    // default constructor call

    Alien1(){
        // super() by default there is a super method call and, it will call the constructor of the parent class
        // that's why it got printed
    }
}

public class OOPS9_4 {

    public static void main(String[] args) {
        Alien1 a = new Alien1();
    }
}
