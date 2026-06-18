//-------------------- INTERFACES ----------------------//

/// ==> Through interface we can achieve 100% abstraction
/// ==> interface can be used to specify our requirement which to be implemented
/// ==> All the methods in an interface are public and abstract irrespective whether we specify or not
/// ==> It's compulsory for an implementing class to override all methods on an interface if implementing class
///     is not overriding all methods of an interface then it must be declared as abstract
/// ==> One interface can have any number of implementing classes
/// ==> We cannot create object/instance of an interface
/// ==> We can create reference of an interface to achieve polymorphism
/// ==> A class will implement an interface using 'implements' keyword

interface Calc{

    void add(int a,int b);
    public abstract void sub(int a,int b);

}

class MyCalc1 implements Calc{

    public void add(int a,int b){
        int res = a + b;
        System.out.println("Res is : "+res);
    }

    public void sub(int a,int b){
        int res = a - b;
        System.out.println("Res is : "+res);
    }
}

class MyCalc2 implements Calc{

    public void add(int a,int b){
        int n1 = a;
        int n2 = b;
        int res = n1 + n2;
        System.out.println("Res is : "+res);
    }

    public void sub(int a,int b){
        int n1 = a;
        int n2 = b;
        int res = n1 - n2;
        System.out.println("Res is : "+res);
    }
}

class Algebra{

    public void cal(Calc c,int a,int b){
        c.add(a,b);
        c.sub(a,b);
    }
}


public class INTERFACES_1 {

    static void main(String[] args) {

        MyCalc1 cal1 = new MyCalc1();
        MyCalc2 cal2 = new MyCalc2();

        Algebra a = new Algebra();

        a.cal(cal1,4,44);
        a.cal(cal2,5,10);
    }
}

