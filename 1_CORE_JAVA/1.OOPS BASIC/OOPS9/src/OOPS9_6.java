class Aeroplane2{

    void flies(){
        System.out.println("Aeroplane is flying");
    }

    void landing(){
        System.out.println("Aeroplane is landing ");
    }
}

/// child class - derived class - subclass
class Cargoplane2 extends Aeroplane2{

    void flies(){
        System.out.println("Aeroplane is flying and this is overridden method as there are some changes from parent class");
    }

    void takeOff(){
        System.out.println("plane is taking off and this specialized method as it is only present in child and not iherited from parent");
    }
}

public class OOPS9_6 {

    static void main(String[] args) {

        /// up-casting - creating parent type reference variable for child type of object

        Aeroplane2 plane = new Cargoplane2();
        // but through this we can only access the parent methods and the overridden methods in
        // child class
        plane.flies();
        plane.landing();

        // Even though the object is Cargoplane2, but the compiler only allows access to members available
        // in the Aeroplane2 class because its reference var is of Aeroplane2 type,and it only knows about
        //  the flies and landing method but not about the takeoff method.
        // why this because the compiler checks the reference type, not the object type.

        // to access the specialized methods then we have to do
        /// down-casting = temporarily Converting a parent reference back into a child reference.
        ((Cargoplane2) plane).takeOff();


        // one more thing in the flies() method due to parent type of reference var
        // output should be "Aeroplane is flying but it is not"

//        Why does this happen? because Java uses Runtime Polymorphism.

//        *At compile time:
//        Reference Type = Aeroplane2

//        *At runtime:
//        Actual Object = Cargoplane2
//
//        *Java asks:
//        Which object's version of flies() should I execute?
//        Since the object is Cargoplane2, it executes Cargoplane2 method but not the Aeroplane method
//
//    *Reference Type decides:
//    Which methods are accessible.
//
//    *Actual Object Type decides:
//    Which overridden method is executed.
    }
}