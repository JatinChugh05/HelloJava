/// -------------------------Ducking the Exception -----------------------//

/// ==> "Ducking" means you don't handle the exception. Instead, you pass the responsibility
///      to the method that called you using the throws' keyword.

/// ==> Now suppose if we write the try and catch block in both cases like in the method where the exception
///     occurs and in the calling method as well as , we know the exception object travels down the hierarchy
///     of the calling functions,now even if we have written the throws keyword still it will be executed by the
///     method itself,where the exception is produced.

/// Difference at a Glance -

/// | Way                   | Keyword     | What happens?                             |
/// | --------------------- | ----------- | ------------------------------------------|
/// | Handle the exception  | `try-catch` |You handle the exception yourself.         |
/// | Duck the exception    | `throws`    |You pass the responsibility to the caller. |
/// | Rethrow the exception | `throw`     |You catch it first,then throw it again manually.|

import java.util.Scanner;

class Alpha1 {

    public void calc() throws ArithmeticException{ /// this throw keyword will tell the calling method to handle the exception
        System.out.println("Alpha Connection Established");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numerator:");
        int num = sc.nextInt();

        System.out.println("Enter the denominator:");
        int den = sc.nextInt();

        int res = num / den;
        System.out.println(res);

        System.out.println("Alpha Connection Terminated");
    }
}

public class EXCEPTION_HAND2_3 {

    public static void main(String[] args) {

        System.out.println("Main Connection Established");
        try {
            Alpha a = new Alpha();
            a.calc();
        }

        catch (ArithmeticException e){
            System.out.println("Exception caught at main method");
        }
        System.out.println("Main Connection Terminated");
    }
}
