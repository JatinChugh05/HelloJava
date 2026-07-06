/// Definition
/// The synchronized keyword is used to ensure that only one thread can access a critical section of code or a shared resource at a time.
/// It provides mutual exclusion (mutex), preventing multiple threads from executing the synchronized code simultaneously.

/// Working flow :
/// Thread
///    │
///    ▼
/// Acquire Lock
///    │
///    ▼
/// Execute Critical Section
///    │
///    ▼
/// Release Lock
///
/// While one thread holds the lock:
///
/// Thread A  ✔ Running
/// Thread B  Waiting
/// Thread C  Waiting

/// When Thread A finishes:
///
/// Lock Released
/// ↓
/// Scheduler selects
/// ↓
/// Thread B


class MyCar implements Runnable{

    @Override
    /// case 1 --> Using Synchronized keyword with the function itself,now in this function only a single thread
    /// can be entered at a time in this functional block

//    synchronized public void run(){
//
//        try {
//            System.out.println(Thread.currentThread().getName() + " has entered a parking lot");
//            Thread.sleep(3000);
//            System.out.println(Thread.currentThread().getName() + " has entered into car");
//            Thread.sleep(3000);
//            System.out.println(Thread.currentThread().getName() + " has started to drive the car");
//            Thread.sleep(3000);
//            System.out.println(Thread.currentThread().getName() + " has came back and parked the car");
//        }
//
//        catch (Exception e) {
//            e.printStackTrace();
//        }

    /// case 2 --> But if we want the particular block to be synchronized only then we can do it like that

    public void run(){

        try {
            System.out.println(Thread.currentThread().getName() + " has entered a parking lot"); /// now this statement can be executed by every thread
            Thread.sleep(3000);

            synchronized (this) { /// after this statement only a single thread and executes at a time
                System.out.println(Thread.currentThread().getName() + " has entered into car");
                Thread.sleep(3000);
                System.out.println(Thread.currentThread().getName() + " has started to drive the car");
                Thread.sleep(3000);
                System.out.println(Thread.currentThread().getName() + " has came back and parked the car");
            }
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }



}
public class MULTI_THREADING1_6 {

    public static void main(String[] args) {

        MyCar car = new MyCar();

        Thread t1 = new Thread(car);
        Thread t2 = new Thread(car);
        Thread t3 = new Thread(car);

        t1.setName("RAMESH");
        t2.setName("SURESH");
        t3.setName("DINESH");

        t1.start();
        t2.start();
        t3.start();
    }
}
