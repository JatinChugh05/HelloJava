class Library implements Runnable{

    String res1 = new String("Java");
    String res2 = new String("DSA");
    String res3 = new String("SpringBoot");





    @Override
    public void run() {
        String name = Thread.currentThread().getName();

        if(name.equals("Student1")){
            try{
                System.out.println("Student1 enters the library");
                Thread.sleep(3000);
                /// the moment student1 get the book,say res1 it acquires the lock,
                synchronized (res1){ /// Here, the thread acquires the lock of the object referenced by res1.It does not lock only the variable res1
                    System.out.println("Student1 has acquired the "+res1);
                    Thread.sleep(3000);
                    synchronized (res2){
                        System.out.println("Student1 has acquired the "+res2);
                        Thread.sleep(3000);
                        synchronized (res3){
                            System.out.println("Student1 has acquired the "+res3);
                            Thread.sleep(3000);
                        }
                    }
                }
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
        else{
            try{
                System.out.println("Student2 enters the library");
                Thread.sleep(3000);
                /// the moment student2 get the book,say res1 it acquires the lock,
                synchronized (res1){ /// Here, the thread acquires the lock of the object referenced by res1.It does not lock only the variable res1
                    System.out.println("Student2 has acquired the "+res1);
                    Thread.sleep(3000);
                    synchronized (res2){
                        System.out.println("Student2 has acquired the "+res2);
                        Thread.sleep(3000);
                        synchronized (res3){
                            System.out.println("Student2  has acquired the "+res3);
                            Thread.sleep(3000);
                        }
                    }
                }
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}


public class MULTI_THREADING2_1 {

    public static void main(String[] args) {

        /// here we are taking example of single resource multiple thread , because two students trying to access the library books
        Library lib = new Library();

        Thread t1 = new Thread(lib);
        Thread t2 = new Thread(lib);

        t1.setName("Student1");
        t2.setName("Student2");

        t1.start();
        t2.start();

    }
}

/// ==============================================================================================================
///                           TIMELINE OF STUDENT1 (t1)              ||          TIMELINE OF STUDENT2 (t2)
/// ==============================================================================================================
///
/// RUNNABLE                                                  || RUNNABLE
///     │                                                     ||     │
/// Scheduler selects                                         || Scheduler selects
///     │                                                     ||     │
///     ▼                                                     ||     ▼
/// RUNNING                                                   || RUNNING
/// Student1 enters library                                   || Student2 enters library
/// Thread.sleep(3000)                                        || Thread.sleep(3000)
///     │                                                     ||     │
///     ▼                                                     ||     ▼
/// TIMED_WAITING (sleep)                                     || TIMED_WAITING (sleep)
///     │                                                     ||     │
///     ▼                                                     ||     ▼
/// RUNNING                                                   || RUNNING
/// Attempts lock on res1                                     || Attempts lock on res1
/// Lock Available ✔                                          || Lock NOT Available ✘
/// Acquires res1                                             || Student1 already owns res1
///     │                                                     ||     │
///     ▼                                                     ||     ▼
/// RUNNING                                                   || BLOCKED (Waiting for res1 lock)
/// Inside synchronized(res1)                                 || Cannot continue
/// Thread.sleep(3000)                                        || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// TIMED_WAITING (Holding res1)                              || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// RUNNING                                                   || Waiting...
/// Attempts lock on res2                                     || Waiting...
/// Lock Available ✔                                          || Waiting...
/// Acquires res2                                             || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// RUNNING                                                   || Waiting...
/// Inside synchronized(res2)                                 || Waiting...
/// Thread.sleep(3000)                                        || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// TIMED_WAITING (Holding res1,res2)                         || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// RUNNING                                                   || Waiting...
/// Attempts lock on res3                                     || Waiting...
/// Lock Available ✔                                          || Waiting...
/// Acquires res3                                             || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// RUNNING                                                   || Waiting...
/// Inside synchronized(res3)                                 || Waiting...
/// Thread.sleep(3000)                                        || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// TIMED_WAITING (Holding res1,res2,res3)                    || Waiting...
///     │                                                     || Waiting...
///     ▼                                                     || Waiting...
/// RUNNING                                                   || Waiting...
/// Leaves synchronized(res3)                                || Waiting...
/// Releases res3                                             || Waiting...
/// Leaves synchronized(res2)                                || Waiting...
/// Releases res2                                             || Waiting...
/// Leaves synchronized(res1)                                || Waiting...
/// Releases res1                                             || Lock becomes available ✔
///     │                                                     ||     │
///     ▼                                                     ||     ▼
/// TERMINATED                                                || RUNNABLE
///                                                           || Scheduler selects
///                                                           ||     │
///                                                           ||     ▼
///                                                           || RUNNING
///                                                           || Acquires res1
///                                                           || Thread.sleep(3000)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || TIMED_WAITING
///                                                           || (Holding res1)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || RUNNING
///                                                           || Acquires res2
///                                                           || Thread.sleep(3000)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || TIMED_WAITING
///                                                           || (Holding res1,res2)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || RUNNING
///                                                           || Acquires res3
///                                                           || Thread.sleep(3000)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || TIMED_WAITING
///                                                           || (Holding res1,res2,res3)
///                                                           ||     │
///                                                           ||     ▼
///                                                           || RUNNING
///                                                           || Releases res3
///                                                           || Releases res2
///                                                           || Releases res1
///                                                           ||     │
///                                                           ||     ▼
///                                                           || TERMINATED