class Gamma{

    public int disp(){

        try{
            System.out.println("Disp method of gamma");
            return 10;
        }

        finally {
            System.out.println("Finally method of gamma"); /// this executes because we use the finally block
            return 20;
        }
    }

}

public class EXCEPTION_HAND3_1 {

    public static void main(String[] args) {

        Gamma g = new Gamma();
        System.out.println(g.disp()); /// here it returns 10, but what if we return something in finally block
    }
}


/// Some Important Points

/// StackOverflowError vs Exception
///
/// Example:
///
/// class Demo {
/// static void A() { B(); }
/// static void B() { A(); }
///
/// ```
/// public static void main(String[] args) {
///     A();
/// }
/// ```
///
/// }
///
/// Output:
/// Exception in thread "main" java.lang.StackOverflowError
///
/// Reason:
/// A() keeps calling B(), and B() keeps calling A(). Every method call is pushed onto the call stack. Since there is no stopping condition, the stack becomes full, causing a StackOverflowError.
///
/// Conclusion:
/// StackOverflowError is NOT an Exception. It is an Error. Both Exception and Error are subclasses of Throwable.
///
/// Throwable
/// ├── Exception
/// └── Error
/// └── StackOverflowError
///
/// Rule:
/// Exceptions are generally recoverable and can be handled.
/// Errors indicate serious JVM/runtime problems and are usually not handled.