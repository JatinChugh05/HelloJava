public class EXCEPTION_HAND3_3 {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Main method established");

        Thread.sleep(5000);

        System.out.println("Main method terminated");
    }

    /// here the jvm calls our main method and handles the exception if occurs

    ///main() does have a caller.
    ///
    /// You don't call main(), the JVM calls it.
    /// Conceptually, Java does something like this:
    /// class JVM {
    ///
    ///     public static void startProgram() {
    ///
    ///         Main.main(args);   // JVM calls your main()
    ///     }
    /// }
    /// You don't see this code because it's inside the JVM.


    /// flow

    /// It means
    /// "I might throw an InterruptedException if someone interrupts me."
    /// Since nobody interrupted the thread,

    /// Thread.sleep(5000)
    ///        ↓
    /// Sleeps for 5 seconds
    ///        ↓
    /// No InterruptedException
    ///        ↓
    /// Program continues


    /// just for knowledge ///

    /// here throwable is the only class in java , any other name ending with able,like serializable
    /// is always a predefined interface rather than a predefined class

    ///                                  Object
    ///                                     │
    ///                                     ▲
    ///                                Throwable
    ///                     ┌───────────────┴───────────────┐
    ///                     │                               │
    ///                   Error                        Exception
    ///                     │                               │
    ///       ┌─────────────┼─────────────┐                ─┼───────────────┐
    ///       │             │             │                 │               │
    /// VirtualMachineError LinkageError AssertionError RuntimeException IOException InterruptedException SQLException
    ///       │                 │                          │               │
    ///       │                 │                          │               ├── EOFException
    ///       │                 │                          │               ├── FileNotFoundException
    ///       │                 │                          │               └── RemoteException
    ///       │                 │                          │
    ///       │                 └── ExceptionInInitializerError
    ///       │
    ///       ├── OutOfMemoryError                        ├── ArithmeticException
    ///       └── StackOverflowError                      ├── NullPointerException
    ///                                                   ├── ClassCastException
    ///                                                   ├── IndexOutOfBoundsException
    ///                                                   │      ├── ArrayIndexOutOfBoundsException
    ///                                                   │      └── StringIndexOutOfBoundsException
    ///                                                   ├── IllegalArgumentException
    ///                                                   │      └── NumberFormatException
    ///                                                   ├── ArrayStoreException
    ///                                                   └── NegativeArraySizeException

    /// Legend
    ////🟩 Unchecked → Error, RuntimeException and all their subclasses.
    /// 🟥 Checked → IOException, InterruptedException, SQLException and their subclasses.
    /// 🟧 Partially Checked → Throwable and Exception (because they contain both checked and unchecked descendants).
}

