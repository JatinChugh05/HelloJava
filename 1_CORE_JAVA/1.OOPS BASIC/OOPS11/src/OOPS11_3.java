//------------------------- FINAL KEYWORD -------------------------//

// Example of class using final keyword
//final class Demo3{
//
//}
//
//class Demo4 extends Demo3{
//
//}

//play()' cannot override 'play()' in 'Demo3'; overridden method is fina
//class Demo3{
//
//    final void play(){
//            System.out.println("he is playing");
//    }
//}
//
//class Demo4 extends Demo3{
//
//    void play(){
//        System.out.println("she is playing");
//    }
//}

//Cannot assign a value to final variable 'x'
//class Demo3{
//
//   final int x = 2;
//     void play(){
//         x = 5; //
//        System.out.println("he is playing");
//    }
//}





public class OOPS11_3 {

    static void main(String[] args) {

///        # Final Keyword
//* Final keyword can be applied to a Class.
//* Final class will not participate in Inheritance i.e. we cannot inherit from a
// final class (a final class cannot be the parent of any class).
//* Final keyword can be applied to a Method.
//* Final methods do participate in Inheritance (final methods will get inherited in child classes).
//  However, we cannot override final methods in a child class/subclass.
//* Final keyword can be applied to a Variable.
//* Final variables behave like Constants, i.e. we cannot reassign or change
//  the value of a final variable once it has been initialized.
//* Static variables can also be final.
//* Final keyword can be applied to static methods.
    }

}

/// -------------------- Effect of final on Static Members --------------------
///
/// 1. final static Variable
/// * A final static variable is a constant.
/// * It must be initialized only once (at declaration or in a static block).
/// * Its value cannot be changed after initialization.
///
/// Example:
/// static final int MAX = 100;
///
/// ------------------------------------------------------
///
/// 2. final static Method
/// * A static method cannot be overridden (it is hidden), so applying final is redundant.
/// * A final static method cannot be hidden or re-declared with the same signature in the child class.
/// * It can be inherited and called, but not redefined.
///
/// Example:
/// class Parent {
///     public static final void show() { }
/// }
///
/// class Child extends Parent {
///     // Error: Cannot hide the final static method.
///     // public static void show() { }
/// }
