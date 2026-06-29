/// through this digram we can understand how it works
///                                 +------------------------------------------------------+
///                                 |                     Throwable                       |
///                                 +------------------------------------------------------+
///                                 | String detailMessage;                               |
///                                 |                                                    |
///                                 | Throwable(String msg)                              |
///                                 | {                                                  |
///                                 |     detailMessage = msg;                           |
///                                 | }                                                  |
///                                 +------------------------------------------------------+
///                                 | getMessage()                                       |
///                                 | toString()                                         |
///                                 | printStackTrace()                                  |
///                                 +------------------------------------------------------+
///                                       ▲
///                                       │
///          detailMessage is used by     │
///          these methods to print       │
///          exception information.       │
///                                       │
///                                 +------------------------------------------------------+
///                                 |                     Exception                       |
///                                 +------------------------------------------------------+
///                                 | Exception(String msg)                              |
///                                 | {                                                  |
///                                 |     super(msg);                                    |
///                                 | }                                                  |
///                                 +------------------------------------------------------+
///                                       ▲
///                                       │
///                                 +------------------------------------------------------+
///                                 |             InvalidCustomerException               |
///                                 +------------------------------------------------------+
///                                 | InvalidCustomerException(String msg)               |
///                                 | {                                                  |
///                                 |     super(msg);                                    |
///                                 | }                                                  |
///                                 +------------------------------------------------------+
///
///       new InvalidCustomerException("Invalid input. Try again!");
///
/// nternally, Java's Throwable class looks something like this (simplified):
/// class Throwable {
///
///     private String detailMessage;
///
///     public Throwable(String msg) {
///         detailMessage = msg;
///     }
///
///     public String getMessage() {
///         return detailMessage;
///     }
/// }

import java.util.Scanner;

class InvalidCustomerException1 extends Exception{

    public InvalidCustomerException1(String msg){
        /// Call Flow ==> RuntimeException -> InvalidCustomerException
        super(msg);
    }
}

class Atm1{

    /// thought these private var as the user the data present in the database
    private int acc = 4545;
    private int pw = 0000;

    /// this is what user will enter while authenticating
    int AccountNo;
    int Password;


    public void input(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the account no:");
        AccountNo = sc.nextInt();

        System.out.println("Enter the password:");
        Password = sc.nextInt();
    }

    public void verify() throws InvalidCustomerException1{ /// see here it is uses the InvalidCustomerException

        if( acc == AccountNo && pw == Password){
            System.out.println("Proceed to withdraw cash");
        }

        else{
//            System.out.println("Ohho! Seems like legend,What's the matter");
//
//            /// we can also give user another chance to enter the credentials
//            input();
//            verify();

            /// comment this out and now we will throws the exception

            InvalidCustomerException1 i = new InvalidCustomerException1("Invalid Credentials!");
            System.out.println(i.getMessage());
            throw i; /// here the exception will be thrown to the caller of this verify method
        }
    }
}

class Bank1{

    public void initiate(){

        Atm1 a = new Atm1();

        /// here the user got the 1st chance to enter credentials
        try {
            a.input();
            a.verify();
        }

        catch(InvalidCustomerException1 recievedobj1){ /// here the thrown 'i' exeption object will be recieved

            System.out.println("Try Again");
            /// here the user again gets the 2nd chance
            try{
                a.input();
                a.verify();
            }

            catch (InvalidCustomerException1 recievedobj2){

                System.out.println("Try Again");
                /// here again the user gets the 3rd chance
                try{
                    a.input();
                    a.verify();
                }

                catch (InvalidCustomerException1 recievedobj3 ){

                    /// finally here we will handle the exception and will invoke the user
                    System.out.println("You are legend,can't be given any more chance");
                }
            }

        }
    }
}



public class EXCEPTION_HAND4_2 {

    public static void main(String[] args) {


        Bank1 b = new Bank1();
        b.initiate();
    }
}
