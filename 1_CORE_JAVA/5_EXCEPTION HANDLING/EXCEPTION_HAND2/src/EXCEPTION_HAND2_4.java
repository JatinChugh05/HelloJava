import java.util.Scanner;

class Alpha2 {

    public void calc() throws ArithmeticException {

        System.out.println("Alpha Connection Established");
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter the numerator:");
            int num = sc.nextInt();

            System.out.println("Enter the denominator:");
            int den = sc.nextInt();

            int res = num / den;
            System.out.println(res);
        }
        catch (ArithmeticException e){
            System.out.println("Exception caught in Alpha");
            throw e;   /// Rethrow - even after caughting the exception in the method we are still manually throwing it
                       /// to the calling function by using the throw keyword with exception reference object
        }              /// it immediately returns to calling method and the below code will not execute

        finally{
        System.out.println("Alpha Connection Terminated");} /// that's why it doesn't execute here,but if we want it to
        /// then we can include that in the finally block,this will now always execute doesn't matter exception occur or not

    }
}



public class EXCEPTION_HAND2_4 {

    public static void main(String[] args) {

        System.out.println("Main Connection Established");
        try {
            Alpha2 a = new Alpha2();
            a.calc();
        }

        catch (ArithmeticException e){
            System.out.println("Exception caught at main method");
        }
        System.out.println("Main Connection Terminated");
    }
}
