/// Case 1 ---------- IF the parent is not throwing any exception ---------------- ///

///// ==> if we create a parent class and child class if now the parent class is not throwing any exception
/////     using the throws keyword then the child can only through the unchecked exception but not the checked one
//
//class Parent{
//
//    public void work(){
//        System.out.println("parents work hard");
//    }
//}
//
//class Child1 extends Parent {
//
//    /// see here we are throwing unchecked Exception through child,because our parent haven't throws any exception
//    /// but we can't declare any checked exception
//    public void work() throws ArithmeticException{
//        System.out.println("Child1 work hard");
//    }
//}
//
//class Child2 extends  Parent{
//    public void work(){
//        System.out.println("Child2 work hard");
//    }
//}

    /// Case 2 ----- IF the parent is throwing the unchecked exception ----- ///
    /// ==> then the child can only through the unchecked exception but not the checked one

//class Parent{
//
//    public void work() throws ArithmeticException{
//        System.out.println("parents work hard");
//    }
//}
//
//class Child1 extends Parent {
//
//    /// see here we are throwing unchecked Exception through child,because our parent haven't throws any exception,
//    /// but we can't declare any checked exception
//    public void work() throws ArithmeticException{
//        System.out.println("Child1 work hard");
//    }
//}
//
//class Child2 extends Parent{
//    public void work() throws InterruptedException{ // here it gives error due to checked exception
//        System.out.println("Child2 work hard");
//    }
//}

import java.io.IOException;

            /// Case 3 ---------- IF the parent is throwing the checked exception ---------///

/// then the child can whether throws the unchecked exception or the checked exception ,but can't throw the
/// partially checked exception that is the Exception class itself.

class Parent{

    public void work() throws IOException { /// checked exception
        System.out.println("parents work hard");
    }
}

class Child1 extends Parent {


    public void work() throws ArithmeticException{ /// unchecked exception
        System.out.println("Child1 work hard");
    }
}

class Child2 extends Parent{
    public void work() throws IOException{  /// throwing checked exception as of same type of parent
        System.out.println("Child2 work hard");
    }
}

/// Rules for Overriding and Exceptions
///     Parent Method	                  Child Method
/// No checked exception	    ❌ Cannot throw a checked exception
/// No checked exception	    ✅ Can throw unchecked exceptions
/// Throws checked exception	✅ Can throw the same checked exception
/// Throws checked exception	✅ Can throw a subclass of that checked exception
/// Throws checked exception	❌ Cannot throw a broader/new checked exception

public class EXCEPTION_HAND3_4 {

}
