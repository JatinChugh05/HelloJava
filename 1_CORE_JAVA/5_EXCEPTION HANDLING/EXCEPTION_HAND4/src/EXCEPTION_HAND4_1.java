/// -------------------------- Custom Exceptions -------------------------- ///


import java.util.Scanner;

/// Custom Exception
/// if we extend the unchecked exception then it will be unchecked But if we extend only Exception class
/// then it can be used as both checked and unchecked exceptions
/// to create our own exception it is necessary to extend any other predefined exception classes
class InvalidCustomerException extends Exception{
}

class Atm{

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

    public void verify() throws InvalidCustomerException{ /// see here it is uses the InvalidCustomerException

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

            InvalidCustomerException i = new InvalidCustomerException();
            throw i; /// here the exception will be thrown to the caller of this verify method
        }
    }
}

class Bank{

    public void initiate(){

        Atm a = new Atm();

        /// here the user got the 1st chance to enter credentials
        try {
            a.input();
            a.verify();
        }

        catch(InvalidCustomerException recievedobj1){ /// here the thrown 'i' exeption object will be recieved

             /// here the user again gets the 2nd chance
             try{
                 a.input();
                 a.verify();
             }

             catch (InvalidCustomerException recievedobj2){

             /// here again the user gets the 3rd chance
                 try{
                     a.input();
                     a.verify();
                 }

                 catch (InvalidCustomerException recievedobj3){

                     /// finally here we will handle the exception and will invoke the user
                     System.out.println("You are legend,can't be given any more chance");
                 }
             }

        }
    }
}



public class EXCEPTION_HAND4_1 {

    public static void main(String[] args) {

        Bank b = new Bank();
        b.initiate();
    }
}
