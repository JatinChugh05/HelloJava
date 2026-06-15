import java.util.Scanner;

class Farmer{

    float pa;
    float td;
    float si;

    static float roi;

    static {
        roi = 2.5f;
    }

    void acceptInput(){

        // scanner class is used to create object sc which refers to the object created from scanner class
        // new Scanner(System.in) - creates a object that reads input from the keyboard.
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the  amount required :");
        pa = sc.nextFloat();

        System.out.println("enter the  time duration required :");
        td = sc.nextFloat();
    }

    void compute(){
        si = (pa*td*roi) / 100.0f;
    }

    void disp(){
        System.out.println("Heloo, your si is :"+si);
    }
}

public class OOPS8_2 {

    static void main(String[] args) {

        System.out.println("Farmer1 :");
        Farmer f1 = new Farmer();
        f1.acceptInput();
        f1.compute();
        f1.disp();

        System.out.println("Farmer2 :");
        Farmer f2 = new Farmer();
        f2.acceptInput();
        f2.compute();
        f2.disp();

        System.out.println("Farmer2 :");
        Farmer f3 = new Farmer();
        f3.acceptInput();
        f3.compute();
        f3.disp();

    }

}
