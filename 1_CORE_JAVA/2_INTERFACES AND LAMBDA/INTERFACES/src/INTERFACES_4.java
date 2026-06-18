/// ==> we can't have constructor in an interface
/// ==> From Java 1.8 or Java 8 in an interface we can have method with body/implementation
/// however that method must be implement using default keyword.
/// ==> default methods of an interface will get inherited to all implementing classes
/// however it's not compulsory for an implementing classes to override default methods
/// of an interface, if the need arrises we can override also
/// ==> from Java 8  we can have static methods in the interface but the static method must
/// not be abstract means it should, must have a body
/// ==> A static method of an interface will not get inherited in implementing classes.






interface Telusko{

    void show();
    default void disp(){
        System.out.println("Hlo everyone");
    }

    static void announcement(){
        System.out.println("we are announcing a party in nov");
    }
}

class Alien implements Telusko{

    public void show(){
        System.out.println("Hello aliens,welcome back");
    }
}


public class INTERFACES_4 {

  public static void main(String[] args) {

        Alien a = new Alien();
        a.disp();
        a.show();
        Telusko.announcement();
    }
}
