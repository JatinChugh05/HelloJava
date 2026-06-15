///  Parent Class - Base Class - Super Class - Object Class
class Aeroplane1{ // parent class extends the object class behind the scenes and
    // hence also called the object class

    void flies(){
        System.out.println("Aeroplane is flying");
    }

    void landing(){
        System.out.println("Aeroplane is landing ");
    }
}

/// child class - derived class - subclass
class Cargoplane1 extends Aeroplane1{

    void flies(){
        System.out.println("Aeroplane is flying and this is overridden method as there are some changes from parent class");
    }

    void takeOff(){
        System.out.println("plane is taking off and this specialized method as it is only present in child and not iherited from parent");
    }
}

public class OOPS9_5 {

    static void main(String[] args) {

        Cargoplane1 c = new Cargoplane1();

        c.landing(); // inherited method
        c.flies();   // overridden  method
        c.takeOff(); // specialized method;
    }

}
