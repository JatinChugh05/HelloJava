//------------------------------- Super keyword ----------------------------------------//
//super is a keyword that refers to the immediate parent class object.
//It is mainly used for:

/// 1.Accessing parent class variables.
/// 2.Accessing parent class methods.
/// 3.Calling parent class constructors.

class parent{

   int i = 10;

    void disp(){
        System.out.println("Disp of parent");
    }
}

class child extends parent{

    int i = 100;

    void display(){

        System.out.println("Disp of child");
        System.out.println("i:"+i);
        System.out.println("i:"+ super.i);
        disp();
        // now here if we want to invoke the parent class disp method then we can do like that
        super.disp();
    }

    void disp(){
        System.out.println("Disp of child");
    }


}
public class OOPS10_2 {

   public static void main(String[] args) {

        // we can use this method of creating object when we have to call only one method
        new child().display();
    }
}
