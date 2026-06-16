// --------- ACCESS SPECIFIERS----- //
// here suppose package as - OOPS10 folder as an example

//        | Access Modifier | Within a Class | Within a Package (Outside Class) | Outside Package (IS-A Relationship) | Outside Package (No Relationship) |
//        | --------------- | -------------- | -------------------------------- | ----------------------------------- | --------------------------------- |
//        | public          | ✓              | ✓                                | ✓                                   | ✓                                 |
//        | protected       | ✓              | ✓                                | ✓                                   | ✗                                 |
//        | default         | ✓              | ✓                                | ✗                                   | ✗                                 |
//        | private         | ✓              | ✗                                | ✗                                   | ✗                                 |


class Alpha {

    int a,b;

    public Alpha(){
        a = 10;
        b = 20;
        System.out.println("Alpha 0 param constructor");
    }

    public Alpha(int a,int b){
        this.a = a;
        this.b = b;
        System.out.println("Alpha 2 param constructor ");
    }
}

class Beta extends Alpha{

    int x,y;

    public Beta(){
        x = 1;
        y = 2;
        System.out.println("Beta 0 param constructor");
    }

    public Beta(int x,int y){
        this.x = x;
        this.y = y;
        System.out.println("Beta 2 param constructor ");
    }

   public void  disp(){
        System.out.println("a:"+a);
        System.out.println("b:"+b);
        System.out.println("x:"+x);
        System.out.println("y:"+y);
    }
}

// now we create another classes to show the parameterized constructor call through super() method call.

class Alpha1 {

    int a,b;

    public Alpha1(){
        a = 10;
        b = 20;
        System.out.println("Alpha1 0 param constructor");
    }

    public Alpha1(int a,int b){
        this.a = a;
        this.b = b;
        System.out.println("Alpha1 2 param constructor ");
    }
}

class Beta1 extends Alpha1{

    int x,y;

    public Beta1(){
        x = 1;
        y = 2;
        System.out.println("Beta1 0 param constructor");
    }

    public Beta1(int x,int y){
        super(4,44);
        this.x = x;
        this.y = y;
        System.out.println("Beta1 2 param constructor ");
    }

    public void  disp(){
        System.out.println("a:"+a);
        System.out.println("b:"+b);
        System.out.println("x:"+x);
        System.out.println("y:"+y);
    }
}

public class OOPS10_1 {

    static void main(String[] args) {
        // 1. here we create instantiation of the child class but still the memory for the parent class constructor
        // instance var is created

        // 2.parent class constructor is also getting executed

        // 3. creating instance for the child class is equivalent == to creating the instance of the parent class

        // why this happens because invoking the child constructor will lead to the super() method call and later
        // which calls the constructor based on the parameters it has in our case it will call to zero param
        // constructor of the parent class.


        /// this all happens in Beta and alpha class
//        Beta b = new Beta();
//        b.disp();

        /// now we will create another Beta1 and alpha1 class in which we pass parameters in super() method call

        // see here the parameterized constructor of the parent class executes because in super method call we
        // pass the 2 arguments this time and i.e it invokes the param constructor of parent class

          Beta1 b1 = new Beta1(1,2);
          b1.disp();

          // for the diagrammatic flow refer to the screenshots
    }
}
