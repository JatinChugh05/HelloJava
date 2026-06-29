import java.util.Scanner;

class UnderAgeException extends Exception{

    public UnderAgeException(String msg){
        super(msg);
    }
}

class  OverAgeException extends Exception{

    public OverAgeException(String msg){
        super(msg);
    }
}

class Applicant{

    int age;

    public void input(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");

        age = sc.nextInt();

    }

    public void verify() throws UnderAgeException, OverAgeException {

        if(age >= 18 && age <=60){
            System.out.println("Proceed with license application");
        }

        else if(age < 18){
            UnderAgeException uae = new UnderAgeException("Have paitence kiddo! Your time will come");
            System.out.println(uae.getMessage());
            throw uae;
        }

        else{
            OverAgeException oae = new OverAgeException("Your time is near! Rest at home");
            System.out.println(oae.getMessage());
            throw oae;
        }
    }
}

class RTO{

    public void initiate(){

        Applicant a = new Applicant();

        /// here we are giving 1st chance
        try {
            a.input();
            a.verify();
        }
        catch (UnderAgeException | OverAgeException e){

            System.out.println("Try Again");
            /// and here the 2nd chance comes
            try {
                a.input();
                a.verify();
            }
            catch (UnderAgeException | OverAgeException e1){
                System.out.println("You are blocked to apply for the license");
            }
        }
    }
}


public class EXCEPTION_HAND4_3 {

    public static void main(String[] args) {

        System.out.println("License Application");
        RTO r = new RTO();
        r.initiate();
    }
}
