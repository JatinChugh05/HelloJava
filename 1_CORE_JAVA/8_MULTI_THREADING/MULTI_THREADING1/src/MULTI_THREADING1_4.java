import java.util.Scanner;
/// There are two methods for Thread Creation 1-> By extending the Thread class, 2-> By directly implementing the Runnable interface
///
///
class Alpha1 implements Runnable{

    /// to decide the task of the thread created we have to define its task under the run method
    @Override
    public void run(){
        Banking();
    }

    public void Banking(){
        System.out.println("Banking Activity Started");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the userNo:");
        int userNo = sc.nextInt();
        System.out.println("Enter the pass:");
        int pass = sc.nextInt();
        System.out.println("Collect your cash");
        System.out.println("Banking Activity Terminated.....");
        System.out.println("***************************");
    }
}

class Beta1 implements Runnable{

    @Override
    public void run(){
        try {
            PrintStars();
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void PrintStars() throws InterruptedException {
        System.out.println("Printing Activity Started");
        for(int i=0;i<=4;i++){
            System.out.println("**");
            Thread.sleep(3000);
        }
        System.out.println("Printing Activity Terminated");
        System.out.println("***************************");
    }
}

class Gamma1 implements Runnable{

    @Override
    public void run(){
        try {
            focus();
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void focus() throws InterruptedException {
        System.out.println("Printing Important Message Started");
        for(int i=0;i<=4;i++){
            System.out.println("Focus is the key");
            Thread.sleep(3000);
        }
        System.out.println("Printing Important Message Terminated");
        System.out.println("***************************");
    }
}
public class MULTI_THREADING1_4 {

    public static void main(String[] args) throws InterruptedException {



        /// to overcome the previous problem we can create different classes for the execution of different activities

        System.out.println("Application Started.....");

        Alpha1 a = new Alpha1();
        Beta1 b = new Beta1();
        Gamma1 g = new Gamma1();


        /// but at that point if we run it still behaves as single threaded

        /// now see our threads are not get created because now we don't have any relation with the Thread class,so
        /// this time thread objects don't get creates,which doesn't lead the creation of the threads
        /// so now we have to explicitly create the thread objects by ourselves, which leads to thread creation



        /// now we also have to  define tasks for those threads

        Thread t1 = new Thread(a); /// that task is inside the run method and that run method is inside the Object 'a'
        Thread t2 = new Thread(b);
        Thread t3 = new Thread(g);


        /// we can also check the status of our thread like whether they are created or not ,see till now it's just
        /// a thread object, threads hasn't been created yet and assigned to the thread scheduler

        System.out.println(t1.isAlive()); /// false
        System.out.println(t2.isAlive()); /// false
        System.out.println(t3.isAlive()); /// false

      /// to make our thread live we should give it to the Thread Scheduler
        t1.start();
        t2.start();
        t3.start();

        /// now if we check the status
        System.out.println(t1.isAlive()); /// true
        System.out.println(t2.isAlive()); /// true
        System.out.println(t3.isAlive()); /// true

        /// if we want our main thread to finish after the execution of those threads then we can do it like that
        /// by this main thread have to wait for these threads
        t1.join();
        t2.join();
        t3.join();


     /// if we write like this
//        t1.start();
//        t2.start();
//        t1.join();
//        t2.join(); /// here through this join() function only the main thread will go to sleeping or waiting not any other
//                   /// threads like we created here.
//
//        /// then the t3 thread will only start executing the process when the t1 and t2 get completed
//
//        t3.start();
//        t3.join();



        System.out.println("Application Terminated......");
    }
}


/// new Thread()
///       │
///       ▼
/// NEW
///       │
///    start()
///       │
///       ▼
/// JVM creates thread
///       │
///       ▼
///   RUNNABLE
///       │
///       ▼
/// Thread Scheduler
///       │
///       ▼
///    RUNNING
///       │
///       ▼
///     run()
///       │
///       ▼
/// (BLOCKED / WAITING / TIMED_WAITING)
///       │
///       ▼
/// RUNNABLE
///       │
///       ▼
/// RUNNING
///       │
///       ▼
/// TERMINATED



/// so this is the flow for the case which is commented :


///                 Main Thread
///                       │
///                       ▼
///                  t1.start()
///                       │
///                       ▼
///            JVM creates Thread t1
///                       │
///                       ▼
///                 RUNNABLE (t1)
///                       │
///                       ▼
///              Thread Scheduler
///                       │
///                       ▼
///                RUNNING (t1)
///
/// ---------------------------------------------------------
///
///                  Main Thread
///                       │
///                       ▼
///                  t2.start()
///                       │
///                       ▼
///            JVM creates Thread t2
///                       │
///                       ▼
///                 RUNNABLE (t2)
///                       │
///                       ▼
///              Thread Scheduler
///                       │
///                       ▼
///                RUNNING (t2)
///
/// ---------------------------------------------------------
///
/// Main Thread
///       │
///       ▼
/// t1.join()
///
///       │
///       ▼
/// Main Thread enters WAITING state
/// until t1 TERMINATES.
///
///       │
///       ▼
/// After t1 finishes...
///
/// Main Thread resumes.
///
///       │
///       ▼
/// t2.join()
///
///       │
///       ▼
/// Main Thread again waits
/// until t2 TERMINATES.
///
///       │
///       ▼
/// After t2 finishes...
///
/// Main Thread resumes.
///
///       │
///       ▼
/// t3.start()
///
///       │
///       ▼
/// JVM creates Thread t3
///       │
///       ▼
/// RUNNABLE
///       │
///       ▼
/// Scheduler
///       │
///       ▼
/// RUNNING
///       │
///       ▼
/// run()
///       │
///       ▼
/// TERMINATED
///
///       │
///       ▼
/// Main Thread prints
///
/// Application Terminated