// --------------------------- INHERITANCE ------------------------------- //
//Inheritance is the process by which one class inherits the data members and methods of another
// class using the extends keyword and that promotes the code reusability

//* Inheritance refers to the process of one class acquiring properties and behavior(methods) of another class
//It is also refers to writing code as hierarchy of classes rather just one class
//* Inheritance can be achieved using extends keyword
//* Inheritance promotes is-A relationship
//* A class which acquires properties and behaviour(methods) of another class
// is referred as Child class or derived class or subclass.
//* A class from where another class is acquiring(Inheriting) properties
// and behaviour(methods) is referred as Parent class or Base class or Super class
//* A class can have many child classes i.e One parent class can have multiple child classes
//* private members of a class will not get inherited. This is to ensure Encapsulation doesn't get affected
// * Multi Level Inheritance allowed ie. one child class can have its parent,and it can have its own parent (refer code file)
// * object class is the parent of all the classses in java. if a class doesn't extend any class
//  explicitly then by default it extends object class or object class will be the parent by default
// * Multiple inheritance is not allowed in java i.e a class extens multiple classes means a child class
// can have a single parent only but a parent can have multiple childs

///  Parent Class - Base Class - Super Class - Object Class
class Aeroplane{ // parent class extends the object class behind the scenes and
    // hence also called the object class

    void flies(){
        System.out.println("Aeroplane is flying");
    }

    void landing(){
        System.out.println("Aeroplane is landing ");
    }
}

/// child class - derived class - subclass
class Cargoplane extends Aeroplane{

}

/// child class
class PassengerPlane extends Aeroplane{

}

public class OOPS9_1 {

    static void main(String[] args) {

        Cargoplane c = new Cargoplane();
        c.flies();
        c.landing();

        PassengerPlane p = new PassengerPlane();
        p.flies();
        p.landing();
    }

}
