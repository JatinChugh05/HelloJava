import java.util.Scanner;
/// There are two methods for Thread Creation 1-> By extending the Thread class, 2-> By directly implementing the Runnable interface
/// now by default we have behavior of the Thread class as well, means now we have 3 different threads along with main
/// whenever we create the object of a Thread class a new thread gets created along with it
 class Alpha extends Thread{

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
         System.out.println("Application Terminated.....");
         System.out.println("***************************");
     }
 }

 class Beta extends Thread{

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

 class Gamma extends Thread{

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
public class MULTI_THREADING1_3 {

    public static void main(String[] args) throws InterruptedException {



        /// to overcome the previous problem we can create different classes for the execution of different activities

        System.out.println("Application Started.....");

        Alpha a = new Alpha(); /// 1st thread created because they all are extending the Thread class
        Beta b = new Beta();   /// 2nd thread created
        Gamma g = new Gamma(); /// 3rd thread created


        /// but at that point if we run it still behaves as single threaded
//        a.run();
//        b.run();
//        g.run();
        /// we have still not given our thread to Thread scheduler , we have to give it so they can work and that
        /// can be done using the 'Start' method

        a.start();
        b.start();
        g.start();

        ///  Now three threads works here to run the three tasks we gave, we don't have any control over the output
        ///  if we don't give the i/o input then the other threads comes in and performs their tasks and hence saving
        /// the cpu cycles



        System.out.println("Application Terminated");
    }
}

/// =========================================================================================================
///                      Thread class implementing Runnable interface
/// =========================================================================================================
///
///
/// +-----------------------------------------+          implements          +-------------------------------------------+
/// |      Runnable (Interface)               |  <------------------------   |          Thread (Class)                  |
/// +-----------------------------------------+                              +-------------------------------------------+
/// |                 Method                  |                              |              Constructors                 |
/// +-----------------------------------------+                              +-------------------------------------------+
/// | + void run()                            |                              | + Thread()                               |
/// |                                         |                              | + Thread(Runnable target)                |
/// | The entry point of the thread.          |                              | + Thread(String name)                    |
/// | Contains the code that                 |                              | + Thread(Runnable target, String name)   |
/// | the thread will execute.               |                              +-------------------------------------------+
/// |                                         |                              |                 Methods                   |
/// |                                         |                              +-------------------------------------------+
/// |                                         |                              | + void run()                             |
/// |                                         |                              |   Calls the run() method on the target   |
/// |                                         |                              |   Runnable object.                       |
/// |                                         |                              |   (If no target, it does nothing.)       |
/// +-----------------------------------------+                              +-------------------------------------------+
///
///
///
/// +---------------------------------------------------------+      +--------------------------------------------------------------+
/// |            Methods of Runnable Interface                |      |           Important Methods of Thread Class                  |
/// +---------------------------------------------------------+      +--------------------------------------------------------------+
/// | Method                  | Description                   |      | Method                     | Description                    |
/// +---------------------------------------------------------+      +--------------------------------------------------------------+
/// | void run()              | Defines the code to be        |      | void start()              | Starts execution of thread.    |
/// |                         | executed by the thread.       |      |                           | Internally calls run().        |
/// |                         | This method must be           |      +--------------------------------------------------------------+
/// |                         | implemented by every class    |      | void run()                | If no Runnable target is       |
/// |                         | implementing Runnable.        |      |                           | provided, this method does     |
/// |                         |                               |      |                           | nothing.                       |
/// | Example:                |                               |      +--------------------------------------------------------------+
/// |                         |                               |      | void sleep(long millis)   | Pauses current thread for      |
/// | public class MyTask     |                               |      |                           | specified time.                |
/// | implements Runnable {   |                               |      +--------------------------------------------------------------+
/// |     public void run() { |                               |      | void join()               | Waits until this thread        |
/// |         System.out.println("Thread is running...");      |      |                           | completes.                     |
/// |     }                   |                               |      +--------------------------------------------------------------+
/// | }                       |                               |      | void yield()              | Temporarily pauses current     |
/// +---------------------------------------------------------+      |                           | thread to allow others to run. |
///                                                                  +--------------------------------------------------------------+
///                                                                  | void setPriority(int p)  | Sets priority (1 to 10).       |
///                                                                  +--------------------------------------------------------------+
///                                                                  | int getPriority()        | Returns thread priority.       |
///                                                                  +--------------------------------------------------------------+
///                                                                  | String getName()         | Returns thread name.           |
///                                                                  +--------------------------------------------------------------+
///                                                                  | void setName(String n)   | Changes thread name.           |
///                                                                  +--------------------------------------------------------------+
///                                                                  | boolean isAlive()        | Checks whether thread is       |
///                                                                  |                           | still running.                 |
///                                                                  +--------------------------------------------------------------+
///                                                                  | void interrupt()         | Interrupts the thread.         |
///                                                                  +--------------------------------------------------------------+
///
///
///
/// +-------------------------------------------------------------------------------------------+
/// |                                         Key Points                                        |
/// +-------------------------------------------------------------------------------------------+
/// | • Runnable has only one method: run().                                                    |
/// | • Thread class implements Runnable interface.                                             |
/// | • Create a Thread object and call start() to begin execution.                             |
/// | • start() → JVM internally calls run().                                                   |
/// | • Never call run() directly; always call start().                                         |
/// +-------------------------------------------------------------------------------------------+
