import java.util.Scanner;

public class EXCEPTION_HAND2_1 {

    public static void main(String[] args) {

        /// common Exceptions that can occurs belwo are :
        /// ==> Entering the neg size of arr
        /// ==> inserting element out of bound of array



        System.out.println("Connection Established");
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter the numerator:");
            int num = sc.nextInt();

            System.out.println("Enter the denominator:");
            int den = sc.nextInt();

            int res = num / den;  ///  but if here we pass the '0' then it will give error or exception at the runtime
            System.out.println(res);

        }
        catch (ArithmeticException e){
            System.out.println("Plz enter a non zero no");
        }

        try {

            System.out.println("kindly enter the size of an array:");
            int size = sc.nextInt();

            /// declaring the arr
            int arr[] = new int[size];

            System.out.println("Kindly enter the element to be inserted in array:");
            int el = sc.nextInt();

            System.out.println("kindly enter position at which el to be inserted:");
            int index = sc.nextInt();
            arr[index] = el;

            System.out.println("Data inserted in an array is:" + arr[index]);
        }

        /// Specific Catch Blocks - like specific block for specific exception
        catch (ArithmeticException e){
            System.out.println("Plz enter non zero no.");
        }

        catch (NegativeArraySizeException e){
            System.out.println("Plz enter the positive size for arr");
        }

        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Be within your limits,don't cross the boundaries");
        }

        /// Generic Catch Block -  we never know what other Exception may occur so we should always give generic catch block
        /// like suppose during entering the el,what if someone added the string as a input then it will throw exception and
        /// here that generic block will handle that.

        /// this exception class is the parent of all others specific exception classes so it should be at last because it
        /// can handle any type of exception and has the highest hierarchy,if it is at first then it will not let other
        /// specific exception classes to execute

        /// now suppose if we got a arithmetic exception but at top we have generic exception class,then it will act like
        /// ArithmeticException obj = new ArithmeticException(); but the obj matches the object type with e = obj
        /// Exception e = new ArithmeticException(); , because of inheritance we can do that and obj is of exception type

        ///  why it executes first if it is placed at above all exceptions
        ///  Because runtime polymorphism is only used when Java has to choose which overridden method to execute.
        ///  In a catch block, Java is not choosing a method. It is choosing a matching type.

        catch (Exception e){
            System.out.println("Some problem occur");
        }

        System.out.println("Connection Terminated");
    }
}
