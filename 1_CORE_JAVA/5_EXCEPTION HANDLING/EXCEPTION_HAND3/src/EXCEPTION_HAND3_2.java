
import java.io.*;

public class EXCEPTION_HAND3_2 {

    public static void main(String[] args) {

        System.out.println("Main method established");


        /// Exception always occurs at Runtime.

        /// For Checked Exceptions:
        /// The compiler does not throw the exception.
        /// It only checks the possibility that a checked exception may occur at runtime.
        /// Therefore, it forces the programmer to handle it using try-catch or declare it using throws.

        /// For Unchecked Exceptions:
        /// The compiler does not perform this check.
        /// If such an exception occurs, it is thrown only at runtime.

//        FileReader fr = new FileReader("data.txt");/// and here the compiler check for exception possibility
        /// because this file doesn't even exists

        System.out.println("Main method terminated");

    }
}
