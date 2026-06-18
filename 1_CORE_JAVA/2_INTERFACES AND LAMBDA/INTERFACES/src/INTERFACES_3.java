/// an interface can't implement other interfaces
/// an interface can extend other interface
/// in an interface we can have variables,however all the variables in an
/// interface are public static final by default


interface Demo1{
    int a = 5; // by default public static final int a = 5;
    void disp();
}

interface Demo2 extends Demo1{
    void show();
}

class Alpha implements Demo2{
    public void disp(){
        System.out.println("focus is the key");
    }

    public void show(){
        System.out.println("Hlo everyone");
    }
}



public class INTERFACES_3 {

    static void main(String[] args) {

//       Demo1 d1 = new Alpha();
//       d1.disp(); // here it shows only disp function because
//        // the other show function will act like a specialized function for Demo1

        Demo2 d2 = new Alpha();
        d2.show();
        d2.disp();

        /// error occurs because final variables acts as a constant
//        Demo1.a = 6;
    }
}
