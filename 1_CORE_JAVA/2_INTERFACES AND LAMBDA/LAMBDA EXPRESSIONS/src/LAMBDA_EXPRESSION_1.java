class Person{

    public void PrintName(){
        System.out.println("Jatin Chugh");
    }

    /// inner class
    /// we make those classes for the restriction purpose where we don't want any other class to access
    /// that Phone class,it's not used widely


    static class  Phone{
        public void details(){
            System.out.println("OnePlus");
        }
    }
}


public class LAMBDA_EXPRESSION_1 {

    public static void main(String[] args) {

        Person p1 = new Person();
        p1.PrintName();

        /// now here the class phone is a member for the Person class so we can't directly create the
        /// object for the Phone class

        Person.Phone ph1 = new Person.Phone();
        ph1.details();

        /// we can also do it like that -: can do it when the inner class is not static

//        Person.Phone ph2 = p1.new Phone();
//        ph2.details();


    }
}
