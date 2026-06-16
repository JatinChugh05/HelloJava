class Demo1{

    static int a;

    public static void disp(){

        a = 10;
        System.out.println(a+ " parent class disp");
    }
}

class Demo2 extends Demo1{

    public static void disp(){
        a = 10;
        System.out.println(a +" child class disp");
    }
}



public class OOPS11_2 {

   public static void main(String[] args) {

        Demo1 d1 = new Demo2();
        d1.disp();

        /// Many students immediately think
        /// "Since the object is Demo2, Demo2's method should run."
        /// That is true only for non-static methods.
        /// For static methods, Java does not look at the object.
        /// It only looks at the reference type.
        /// The reference type is -> Demo1

        System.out.println("***************************");

        Demo2 d2 = new Demo2();
        d2.disp();


        /// ---------------- important points --------------------//
//
//         * Static methods do get inherited (We can inherit static methods).
//         * Whenever we try to override a static method in a Child class,
//           it will hide the Parent class's static method. 
//         * It will behave like a specialized method of the Child class.
//         * Method Overriding does not occur here; instead, Method Hiding occurs.
//         * We cannot truly override a static method in a Child class.
    }

}
