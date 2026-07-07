/// ------------------------------ Daemon Thread ---------------------------------- ///


class MSWord extends Thread{

    @Override
    public void run(){

        String name = Thread.currentThread().getName();
        if(name.equals("TYPE")){
            typing();
        }
        else if (name.equals("SPELL")) {
            spellCheck();
        }
        else  {
            autoSaving();
        }
    }


    public void typing(){

        try {
            for(int i=0;i<3;i++){
                System.out.println("Typing....");
                Thread.sleep(3000);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    public void spellCheck(){

        try {
            /// normally if we use infinite loop it executes infinity,but here in case of daemon thread activity it
            /// simply follows the primary thread activity ,
            /// here primary thread -> TYPE
            /// Secondary threads -> SPELL & SAVING
            for(;;){
                System.out.println("spellCheck....");
                Thread.sleep(3000);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    public void autoSaving(){

        try {
            for(;;){
                System.out.println("autoSaving....");
                Thread.sleep(3000);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }
}




public class MULTI_THREADING2_3 {

    public static void main(String[] args) {

        MSWord ms1 = new MSWord();
        MSWord ms2 = new MSWord();
        MSWord ms3 = new MSWord();

        ms1.setName("TYPE");
        ms2.setName("SPELL");
        ms3.setName("SAVING");

        ms2.setDaemon(true);
        ms3.setDaemon(true);

        /// setting priority
        ms2.setPriority(4);
        ms3.setPriority(3);

        ms1.start();
        ms2.start();
        ms3.start();
    }
}


/// ================================ DAEMON THREAD =================================
///
/// Definition:
/// -----------
/// A Daemon Thread is a background (service) thread that supports the execution of
/// user threads. It performs secondary/background tasks and does not prevent the JVM
/// from shutting down.
///
/// Key Points:
/// -----------
/// 1. Java has two types of threads:
///    • User Thread (Foreground Thread)
///    • Daemon Thread (Background Thread)
///
/// 2. User Thread:
///    • Performs the main application task.
///    • JVM waits for all user threads to finish before terminating.
///
/// 3. Daemon Thread:
///    • Performs supporting/background activities.
///    • JVM does NOT wait for daemon threads to finish.
///    • Automatically terminates when the last user thread terminates.
///
/// 4. A thread can be made daemon only BEFORE calling start().
///    Syntax:
///        thread.setDaemon(true);
///
/// 5. To check whether a thread is daemon:
///        thread.isDaemon();
///
/// 6. Main Thread is always a User Thread (not daemon).
///
/// 7. Child threads inherit the daemon status of their parent thread by default.
///
/// Important Rule:
/// ---------------
/// If at least ONE user thread is alive
///         ↓
/// Daemon threads continue executing.
///
/// If ALL user threads terminate
///         ↓
/// JVM immediately starts shutdown.
///         ↓
/// All daemon threads are terminated automatically,
/// even if they have not completed their work.
///
/// Common Uses:
/// ------------
/// • Garbage Collection
/// • Auto Saving
/// • Spell Checking
/// • Background Monitoring
/// • Logging
/// • Cache Cleanup
/// • Timer Services
///
/// Advantages:
/// -----------
/// • Performs background work automatically.
/// • No need to stop it manually.
/// • Frees system resources when application ends.
///
/// Disadvantages:
/// --------------
/// • JVM may terminate it at any time after all user threads finish.
/// • Not suitable for critical tasks like:
///     - Saving important files
///     - Database Transactions
///     - Payment Processing
/// because they may not complete.
///
/// Common Misconceptions:
/// ----------------------
/// ❌ Daemon thread executes after user thread finishes.
/// ✔ Wrong.
///
/// ❌ Daemon thread executes the same number of times as the user thread.
/// ✔ Wrong.
///
/// ❌ Daemon thread is guaranteed to execute one last time before JVM exits.
/// ✔ Wrong.
///
/// ✔ Correct Understanding:
/// A daemon thread executes concurrently with user threads whenever the scheduler
/// gives it CPU time. It keeps running only while at least one user thread exists.
/// When the last user thread terminates, the JVM terminates all daemon threads
/// without waiting for them to finish.
///
/// Memory Trick:
/// -------------
///                  USER THREAD
///                        │
///              Main Application Work
///                        │
///                        ▼
///              JVM WAITS FOR IT
///
/// --------------------------------------------------
///
///                DAEMON THREAD
///                        │
///             Background / Supporting Work
///                        │
///                        ▼
///            JVM DOES NOT WAIT FOR IT


/// Thread priority in Java is NOT guaranteed.
///
/// Reason:
/// • Java threads are managed by the JVM.
/// • The JVM maps Java threads to the operating system's native threads.
/// • The operating system's scheduler is responsible for deciding which thread gets CPU time.
/// • Most modern operating systems treat Java thread priorities only as hints and may ignore them.
/// • Therefore, a higher-priority Java thread is NOT guaranteed to execute before a lower-priority thread.
///
/// Conclusion:
/// Thread priority only suggests the preferred execution order to the scheduler; it does not guarantee it.