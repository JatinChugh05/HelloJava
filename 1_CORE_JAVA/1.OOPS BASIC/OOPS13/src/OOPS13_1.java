/// --------------------------- Abstract keyword  ------------------------------- ///
/// # Abstract Keyword & Interface
/// => In Java, we can have methods without a body/implementation and with only a signature.
///  Such methods must be declared as abstract using the `abstract` keyword.
/// (Abstract methods are those methods which do not have a body or implementation).
/// => If even one method is declared as abstract in a class, then the class must also be declared as abstract.
/// => An abstract class can have all methods as abstract.
/// => An abstract class can have some abstract methods and some concrete methods (methods with a body).
/// (However, if even one method is abstract, the class must be declared as abstract.)
/// => We can't create an object/instance of an abstract class.
/// => However, we can create a reference of an abstract class to achieve polymorphism.
/// > An abstract class can have a constructor. However, it gets executed because
/// of the super() call present in child classes.
/// => We cannot make a constructor abstract; it is illegal.
/// => We can declare a class as abstract and methods as abstract,however we can't make variables abstract
/// => we can't use *final* with abstract because for abstraction we want someone should extend and can implement the
///  methods but if we use final then how can any class inherit that so we can't use the final keyword
/// => Abstract method can't be final,because abstract methods must get overriden in the child classes,
/// but we can't overriden the final methods so hence its illegal to make abtract methods final.

/// Why do we use the abstract keyword?
/// 1.To create incomplete/blueprint classes.
/// 2.To prevent object creation of incomplete classes.
/// 3.To force child classes to implement important methods.
/// 4.To achieve abstraction.
/// 5.To support runtime polymorphism.


abstract class AeroPlane{

    public abstract void takingOff();

    public abstract void fly();

    public abstract void landing();
}

class CargoPlane extends AeroPlane{

   ///Abstract methods are inherited by the child class.If the child class implements all inherited abstract methods,
   /// it becomes a concrete class.If it does not implement all of them,then the child class must also be declared abstract
    public void takingOff(){
        System.out.println("Cargoplane must takeoff");
    }

    public void fly(){
        System.out.println("Cargoplane is flying");
    }

    public void landing(){
        System.out.println("Cargoplane is landing");
    }
}

class FighterPlane extends AeroPlane{

    public void takingOff(){
        System.out.println("Fighter-plane must takeoff");
    }

    public void fly(){
        System.out.println("Fighter-plane is flying");
    }

    public void landing(){
        System.out.println("Fighter-plane is landing");
    }
}

class PassengerPlane extends AeroPlane{

    public void takingOff(){
        System.out.println("PassengerPlane must takeoff");
    }

    public void fly(){
        System.out.println("PassengerPlane is flying");
    }

    public void landing(){
        System.out.println("PassengerPlane is landing");
    }
}


public class OOPS13_1 {

    static void main(String[] args) {

        /// we can't create objects/instances for the abstract class,
        /// abstract class means that it must have one method of abstract type means
        /// that is incomplete and has no body or implementation part , but it just has the signature
//          AeroPlane ap = new AeroPlane();
    }

}
