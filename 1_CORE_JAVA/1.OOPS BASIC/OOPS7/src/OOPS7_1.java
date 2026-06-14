//A static variable is a variable that belongs to the class itself, not to individual objects.

//1.Only one copy of a static variable exists, no matter how many objects are created.
//2.It is shared by all objects of the class.

//Why Use Static Variables?

//Use static variables when the value should be common for all objects.
//Examples ---
//College name for all students.
//Company name for all employees.
//Bank name for all accounts.
//Total number of objects created



class Demo{

    // static variables
    static int a,b,c;
    int x,y,z;

    // these static variables can be initialized in the static initialization block
    // *** we can't use the instance var in the static block because to have any memory for instance variable say
    // int x,y,z then we have to create object but in case of static var we can simply invoke the static components
    // by the class name .


    static {
        System.out.println("Static init block");
        a = 8;
        b = 9;
        c = 10;
    }

    // we can also create static methods and inside that we can also access static var

    static void disp(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
public class OOPS7_1 {

    public static void main(String[] args) {

        // see we can invoke the static method that we created in a class by directly
        // using the class name and hence no need of creating any object
        // *** hence static components in the class are object independent ***

        Demo.disp();
    }

}
