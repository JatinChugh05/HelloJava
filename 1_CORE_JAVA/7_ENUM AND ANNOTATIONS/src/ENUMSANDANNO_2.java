/// --------------------------- ANNOTATIONS ----------------------------- ///

/// Annotations provide extra information (metadata) about classes, methods, variables, or other program elements.
/// They do not directly change your code. Instead, they are used by:
///
/// the compiler,
/// the JVM,
/// or frameworks like Spring and Hibernate.
///
/// Think of an annotation as a label or instruction attached to code.

/// Why use it?
/// Suppose you accidentally write
///
/// class Dog extends Animal{
///
///     @Override
///     void sounds(){   // mistake
///     }
/// }
/// Compiler says :
/// Method does not override method from superclass
/// Without @Override, this typo would silently create a new method instead of overriding the parent's method.

class Animal{

    void sound(){
        System.out.println("Animal");
    }

}

class Tiger extends Animal{

    @Override
    void sound(){
        System.out.println("Bark");
    }
}




public class ENUMSANDANNO_2 {

    public static void main(String[] args) {

        Tiger t = new Tiger();
        t.sound();
    }
}
