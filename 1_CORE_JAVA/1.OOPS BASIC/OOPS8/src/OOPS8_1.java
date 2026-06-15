// see here we got a printed as 0 and not 10 because firstly
// when the class is loaded then the static variable gets the
// space in the heap and initialized with the value = 0;
// later the static init block execute
// and at that time value of a = 0

class Demo{

    static {
        disp();
    }

    static int a = 10;

    static void disp(){
        System.out.println(a);
    }
}


public class OOPS8_1 {

    public static void main(String[] args) {

        Demo d1 = new Demo();
    }
}
