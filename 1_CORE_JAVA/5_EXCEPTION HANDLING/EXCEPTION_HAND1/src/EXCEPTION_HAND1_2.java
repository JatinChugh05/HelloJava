import java.util.Scanner;

public class EXCEPTION_HAND1_2 {

    public static void main(String[] args) {

        /// same previous example using try and catch block

        System.out.println("Connection Established");

        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the numerator:");
            int num = sc.nextInt();

            System.out.println("Enter the denominator:");
            int den = sc.nextInt();

            int res = num / den;  //  but if here we pass the '0' then it will give error or exception at the runtime
            System.out.println(res);
        }

        catch (Exception e){
            System.out.println("Please enter the non-zero denominator ");
        }
        System.out.println("Connection Terminated");
    }
}
