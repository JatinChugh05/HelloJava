import java.util.Scanner;

class Alpha{

    public void calc(){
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

class Beta{

    public void disp(){

        System.out.println("Beta Connection Established");
        Alpha a = new Alpha();
        a.calc();
        System.out.println("Beta Connection Established");

    }

}


public class EXCEPTION_HAND2_2 {

    public static void main(String[] args) {

        System.out.println("Main Connection Established");
        Beta b = new Beta();
        b.disp();
        System.out.println("Main Connection Terminated");
    }
}

/// if the exception  is not handled in one method then it will automatically propagate to its calling method and
/// if in case their no exception handling in the calling methods as well then at last it will
/// go to the default exception handler,see below Eg how the exception objects travels from calc -> disp -> main -> DEH

///  Exception in thread "main" java.lang.ArithmeticException: / by zero
/// 	at Alpha.calc(EXCEPTION_HAND2_2.java:17)
/// 	at Beta.disp(EXCEPTION_HAND2_2.java:30)
/// 	at EXCEPTION_HAND2_2.main(EXCEPTION_HAND2_2.java:44)