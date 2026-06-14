// firstly the jvm will load the class in class loader subsystem and during the linking stage
// if there is any static var then the heap space will be allocated to it and then in the initialization
// stage the static block will be executed and the static var will be initialized

// now step 1
// the OOPS 7_2 class will  be  loaded and the main method will get the stack space now it's understood
// why main method is having static keyword because we don't want to create object everytime and call
// main method  therefore using the static key word with main method we can call the main function directly

// step - 2
// Demo1 class will be loaded and the space will be allocated in heap area if any static var is present
// and also the static block will be executed

// Step - 3
// d1 object is created and space is allocated in the heap area

// step - 4
// now the call goes to default constructor, and before it actually executes it body it
// *** first executes the java initialization block then comes back to the body of default constructor***
// *** Java initialization block will execute during the object creation and before constructor execution *** .

class Demo1{

    static int a,b,c;
    int x,y,z;


    static {
        System.out.println("Static init block");
        a = 8;
        b = 9;
        c = 10;
    }


    static void disp(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }

    // Java initialization block
    // this block will execute first when we call the constructor
    {
        x = 20;
        y = 30;
        z = 40;
        System.out.println("java init block");
    }

    Demo1(){
        System.out.println("Constructor");
    }

    void disp1(){
        System.out.println("non static method");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }
}

public class OOPS7_2 {

    public static void main(String[] args) {

        Demo1.disp();

        Demo1 d1  = new Demo1();
        d1.disp1();

//        Demo1 d2 = new Demo1 ();
//        d2.disp1();
    }
}
