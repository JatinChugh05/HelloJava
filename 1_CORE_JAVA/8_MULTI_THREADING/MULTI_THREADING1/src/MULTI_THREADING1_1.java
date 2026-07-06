public class MULTI_THREADING1_1 {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Application Started");

        Thread t = Thread.currentThread();
        System.out.println(t.getName());
        System.out.println(t.getPriority());
        t.sleep(3000);

        /// we can also set the thread name and the priority by ourselves

        t.setName("Telusko");
        t.setPriority(4);
        System.out.println(t.getName());
        System.out.println(t.getPriority());
        System.out.println("Application Terminated");
    }
}

/// 1. Multithreading is a feature of Java that allows multiple threads to execute concurrently within a single process.
///
/// 2. Every Java program starts with one thread called the Main Thread, which is created automatically by the JVM.
///
/// 3. A Thread is the smallest unit of execution, while a Process is an independent running program.
///
/// 4. Threads inside the same process share:
///    • Heap Memory
///    • Objects
///    • Class Variables (Static Variables)
///    • Resources (Files, Network Connections)
///
/// 5. Every thread has its own:
///    • Stack Memory
///    • Program Counter (PC Register)
///    • Local Variables
///    • Method Call Stack
///
/// 6. Multithreading is used to:
///    • Improve performance
///    • Increase CPU utilization
///    • Execute multiple tasks simultaneously
///    • Keep applications responsive (UI, Web Servers, Games, etc.)
///
/// 7. On a Single-Core CPU:
///    • Threads execute using Context Switching.
///    • Only one thread runs at a time.
///
/// 8. On a Multi-Core CPU:
///    • Multiple threads can execute truly in parallel.
///
/// 9. The Thread Scheduler (provided by JVM with OS support) decides:
///    • Which thread gets CPU time
///    • When a thread starts
///    • When it pauses
///    • When another thread runs
///
/// 10. Since threads share memory, problems like Race Condition can occur when multiple threads modify shared data simultaneously.
///
/// 11. Java provides Synchronization mechanisms such as:
///     • synchronized keyword
///     • Locks
///     • Concurrent Utilities
/// to ensure thread safety.
///
/// 12. Multithreading is widely used in:
///     • Spring Boot Applications
///     • Web Servers
///     • Database Operations
///     • File Processing
///     • Network Programming
///     • Asynchronous Tasks
///     • Background Services