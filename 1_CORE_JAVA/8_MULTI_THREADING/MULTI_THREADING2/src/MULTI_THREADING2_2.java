class Library1 implements Runnable{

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
        /// now if we write the resources order in reverse as of the student1,then it will lead to *deadlock*
        else{
            try{
                System.out.println("Student2 enters the library");
                Thread.sleep(3000);
                /// the moment student2 get the book,say res1 it acquires the lock,
                synchronized (res3){ /// Here, the thread acquires the lock of the object referenced by res1.It does not lock only the variable res1
                    System.out.println("Student2 has acquired the "+res3);
                    Thread.sleep(3000);
                    synchronized (res2){
                        System.out.println("Student2 has acquired the "+res2);
                        Thread.sleep(3000);
                        synchronized (res1){
                            System.out.println("Student2  has acquired the "+res1);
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


public class MULTI_THREADING2_2 {

    public static void main(String[] args) {

        /// here we are taking example of single resource multiple thread , because two students trying to access the library books
        Library1 lib = new Library1();

        Thread t1 = new Thread(lib);
        Thread t2 = new Thread(lib);

        t1.setName("Student1");
        t2.setName("Student2");

        t1.start();
        t2.start();

    }
}

/// ===================================================================================================================
///                      TIMELINE OF STUDENT1 (t1)               ||             TIMELINE OF STUDENT2 (t2)
/// ===================================================================================================================
///
/// RUNNABLE                                                    || RUNNABLE
///     │                                                       ||     │
/// Scheduler selects                                           || Scheduler selects
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// RUNNING                                                     || RUNNING
/// Student1 enters library                                     || Student2 enters library
/// Thread.sleep(3000)                                          || Thread.sleep(3000)
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// TIMED_WAITING (sleep)                                       || TIMED_WAITING (sleep)
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// RUNNING                                                     || RUNNING
/// Attempts lock on res1                                       || Attempts lock on res3
/// Lock Available ✔                                            || Lock Available ✔
/// Acquires res1                                               || Acquires res3
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// RUNNING                                                     || RUNNING
/// Holding res1                                                || Holding res3
/// Thread.sleep(3000)                                          || Thread.sleep(3000)
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// TIMED_WAITING (Holding res1)                                || TIMED_WAITING (Holding res3)
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// RUNNING                                                     || RUNNING
/// Attempts lock on res2                                       || Attempts lock on res2
/// Lock Available ✔                                            || Lock NOT Available ✘
/// Acquires res2                                               || Student1 already owns res2
///     │                                                       ||     │
///     ▼                                                       ||     ▼
/// RUNNING                                                     || BLOCKED (Waiting for res2)
/// Holding res1,res2                                           || Holding res3
/// Thread.sleep(3000)                                          || Waiting...
///     │                                                       || Waiting...
///     ▼                                                       || Waiting...
/// TIMED_WAITING                                               || Waiting...
/// (Holding res1,res2)                                         || Waiting...
///     │                                                       || Waiting...
///     ▼                                                       || Waiting...
/// RUNNING                                                     || Waiting...
/// Attempts lock on res3                                       || Waiting for res2...
/// Lock NOT Available ✘                                        ||
/// Student2 already owns res3                                  ||
///     │                                                       ||
///     ▼                                                       ||
/// BLOCKED (Waiting for res3)                                  || BLOCKED (Waiting for res2)
/// Holding res1,res2                                           || Holding res3
/// Waiting forever...                                          || Waiting forever...
///     │                                                       ||     │
///     │                                                       ||     │
///     └────────────────────── DEADLOCK ───────────────────────┴─────┘
///
/// Student1 waits for res3.
/// Student2 waits for res2.
///
/// Neither thread can continue.
/// Neither thread releases its current lock.
///
/// Program hangs forever.