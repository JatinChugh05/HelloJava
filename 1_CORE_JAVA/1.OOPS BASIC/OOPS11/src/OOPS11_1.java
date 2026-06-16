//import java.security.PublicKey;

/// ---------- rules for override the methods in child class --------------//

class Plane{
/// using this class and fighter class just for the rule 3 example
}

class FighterPlane extends Plane{

}


class Animal{

    public void eat(){
        System.out.println("Animals are required to eat");
    }

    public void running(){
        System.out.println("Animal is running");
    }

    public Plane sleep(){
        System.out.println("Animal is sleeping");
        Plane p = new Plane();
        return p;
    }

    public void play(String name){
        System.out.println("Animal is playing");
    }
}

class Tiger extends Animal{
    /// rule 1 : we can't reduce the visibility,while overriding inherited methods
    /// because in the parent class eat() is of public type not the default type.
    /// but there is no issue if we increase their visibility

//    void eat(){
//        System.out.println("tiger is eating");
//    }

    /// rule 2 : we can't change the return type of the primitives inherited methods

//    public int running(){
//        System.out.println("tiger is running");
//        return 10;
//    }

    /// rule 3 : co-variant return type are those where there is (is - A) relationship
    /// so in co-variant return types we have a parent child relation bw their return types
    /// means return types ke khud ke bich me parent child relation agr ho to then we
    /// can override the return type as well here fighterplane is a return type and is
    /// a child of the plane , kyuki dono return types relation me hai

    public FighterPlane sleep(){
        System.out.println("Tiger is sleeping");
        FighterPlane f = new FighterPlane();
        return f;
    }

    /// rule 4 : we can't change the methods while inheriting the methods.

    public void play(String name){
        System.out.println("Tiger is playing"); // this is overridden method
    }

    // but this is not because if we change the param then the concept of method overloading comes

    public void play(){
        System.out.println("Tiger is playing"); // this is method overloading not method overriding beacuse of the
        // change in the parameters, and therefore it is now considered as *** SPECIALIZED METHOD *** because it is
        // not present in the parent class
    }

    /// rule 5 : private members of the class will never get inherited in the child class and since making that
    /// same method in the child class will lead to specialized method, because private never gets inherited


}

public class OOPS11_1 {

    public static void main(String[] args) {

///        Method Overloading

//* Methods have the same name but different parameters.
//* Occurs in the same class.
//* Return type may be same or different.
//* Promotes Compile-Time Polymorphism.

///        Method Overriding

//* Methods have the same name and same parameters.
//* Occurs between Parent and Child classes (Inheritance).
//* Return type must be the same as the parent class or it can be Covariant.
//* Promotes Run-Time Polymorphism.

    }
}
