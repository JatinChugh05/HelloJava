/// ==> A class can implement multiple interfaces
/// ==> A class can extend another class and can also implement one or more interfaces at a time,
///     in this case it must extends a class first and then later implements an interface
interface Calc1{

    void add(int a,int b);
    public abstract void sub(int a,int b);

}

interface Calc2{

    int multi(int a,int b);
    int div(int a,int b);

}


class MyCalc3 implements Calc1,Calc2{

    public void add(int a,int b){
        int res = a + b;
        System.out.println("Res is : "+res);
    }

    public void sub(int a,int b){
        int res = a - b;
        System.out.println("Res is : "+res);
    }

    public int multi(int a, int b){
        return a * b;
    }

    public int div(int a, int b){
        return a / b;
    }
}

class MyCalc4 implements Calc1,Calc2{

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

    public int multi(int a, int b){
        int n1 = a;
        int n2 = b;
        int res = n1 * n2;
        return res;
    }

    public int div(int a, int b){
        int n1 = a;
        int n2 = b;
        int res = n1 / n2;
        return res;
    }
}


public class INTERFACES_2 {

    static void main(String[] args) {

        MyCalc3 c = new MyCalc3();
        MyCalc4 d = new MyCalc4();

        c.add(2,2);
        c.sub(2,2);
        System.out.println( c.multi(2,2));
        System.out.println( c.div(2,2));

        d.add(4,4);
        d.sub(4,4);
        System.out.println( d.multi(4,4));
        System.out.println( d.div(4,4));

        // see if here we try to up-casting
        Calc1 cal = new MyCalc3();
        /// we can only call the methods which are declared in Calc1 interface,but can't call the methods
        /// declared in the other interfaces
//        cal.add();

    }

}
