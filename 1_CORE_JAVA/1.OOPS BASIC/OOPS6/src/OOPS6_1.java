// in every constructor firstly there is a super() method call which later invokes the parent class constructor
// this super method call happens everytime either we can call it explicitly or it can be can implicitly by the
// compiler when any constructor is called

// exception  - when there is no super method call that is at time there is this() method call
// similarly there is a this() method call and which calls the constructor of the same class. and it depends on
// the no. of the arguments which constructor of the same class will be called.

// only one of the above method call can be present at one time

class Demo{

    int num1;
    int num2;

    // zero parameterized constructor
    Demo(){
        super();
        System.out.println(" 0 parameter constructor ");
    }

    // 2 parameters
    Demo(int num1,int num2){
        this(num1); // this will call the constructor with the 1 argument only
        this.num1 = num1;
        this.num2 = num2;
        System.out.println(" 2 parameter constructor ");
    }

    // 1 parameter only

    Demo(int num1){
        this(); // this will call the constructor with 0 arguments
        this.num1 = num1;
        num2 = 44;
        System.out.println(" 1 parameter constructor");
    }

    void display(){
        System.out.println(" num1:" +num1);
        System.out.println(" num2:" +num2);
    }
}


public class OOPS6_1 {

    public static void main(String[] args) {

        Demo d1 = new Demo(4);
        d1.display();

        System.out.println("***************************");

        // here in this example we are calling one constructor through another constructor and similarly forming a
        // chain by calling and this process is called constructor chaining.
        Demo d2 = new Demo(80,90);
        d2.display();
    }
}
