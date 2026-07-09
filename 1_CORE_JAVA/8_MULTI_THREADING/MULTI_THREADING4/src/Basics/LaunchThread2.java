package Basics;

public class LaunchThread2 implements Runnable {

    public static void main(String[] args) {

        /// we can also do it like that
        System.out.println("Main Thread");
        Thread t = new Thread(new LaunchThread2());
        t.start();

        //// we know runnable is a interface,and we can create implement a interface like that within anonymous class

        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Task of thread 2");
            }
        };

        Thread t1 = new Thread(r);
        t1.start();
    }

    public void run(){
        System.out.println("Task of thread");
    }
}
