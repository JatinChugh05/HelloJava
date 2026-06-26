/// Exception in Java
/// ==> An Exception is an unexpected event or error that occurs during the execution
///     of a program and disrupts the normal flow of the program.
///     In simple words, an exception happens when something goes wrong while the program is running.

///  Examples
///  ==> Dividing a number by zero
///  ==> Accessing an invalid array index
///  ==> Reading a file that does not exist

/// ==> The 'try' block contains the code that may generate an exception.
/// ==> The catch block handles the exception if it occurs in the corresponding try block.

/// Working of try-catch

/// ==> The JVM executes the code inside the try block.
/// ==> If no exception occurs, the catch block is skipped.
/// ==> If an exception occurs:
///     The remaining code in the try block is skipped.
///     Control jumps to the matching catch block.
/// ==> After the catch block executes, the program continues normally.

import java.util.Scanner;

public class EXCEPTION_HAND1_1 {

    public static void main(String[] args) {

        System.out.println("Connection Established");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numerator:");
        int num = sc.nextInt();

        System.out.println("Enter the denominator:");
        int den = sc.nextInt();

        int res = num / den;  ///  but if here we pass the '0' then it will give error or exception at the runtime
        System.out.println(res);

        System.out.println("Connection Terminated");

    }
}
