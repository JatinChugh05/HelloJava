class Producer extends Thread{

    Queue q;
    int i=1;

    public Producer(Queue q){
        this.q = q;
    }

    public void run(){

        while (true){
            q.produce(i++);
        }
    }

}

class Consumer extends Thread {

    Queue q;
    public Consumer(Queue q){
        this.q = q;
    }

    public void run(){

        while (true){
            q.consume();
        }
    }

}

class Queue{

    int data;
    Boolean flag = false;

    synchronized public void produce(int i){

        try {
            if(flag == true){
                System.out.println("Producer in wait state");
                wait();
            }
            else {
                data = i;
                System.out.println("I have produced data" + data);
                flag = true;
                notify();
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

   synchronized public void consume(){

        try {
            if(flag == false){
                System.out.println("Consumer in wait state");
                wait();
            }
            else {
                System.out.println("I have consumed data" + data);
                flag = false;
                notify();
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}



public class MULTI_THREADING3_1 {

    public static void main(String[] args) {


        Queue q = new Queue();
        Producer p = new Producer(q);
        Consumer c = new Consumer(q);

        p.start();
        c.start();

    }

}


/// ================================ PRODUCER - CONSUMER FLOW =================================
///
/// Initial State
/// -------------
/// Queue Object
/// -------------
/// data = 0
/// flag = false
///
/// Meaning:
/// --------
/// flag = false  ---> Queue is EMPTY
/// flag = true   ---> Queue contains DATA
///
///
/// ============================================================================================
/// STEP 1 : main() starts
/// ============================================================================================
///
/// Queue q = new Queue();
///
/// Producer p = new Producer(q);
///
/// Consumer c = new Consumer(q);
///
/// Both Producer and Consumer receive the SAME Queue object reference.
///
///                 Queue Object
///                +-------------+
///                | data = 0    |
///                | flag=false  |
///                +-------------+
///                   ▲        ▲
///                   │        │
///             Producer.q  Consumer.q
///
///
/// ============================================================================================
/// STEP 2 : Threads are started
/// ============================================================================================
///
/// p.start();
/// c.start();
///
/// Producer  ---> RUNNABLE
/// Consumer  ---> RUNNABLE
///
/// Thread Scheduler decides which thread executes first.
///
/// Assume Producer gets CPU first.
///
///
/// ============================================================================================
/// STEP 3 : Producer enters produce()
/// ============================================================================================
///
/// Producer
///
///       │
///       ▼
/// Acquire Queue Object Lock
///       │
///       ▼
/// Checks
///
/// if(flag == true)
///
/// Current value
///
/// flag = false
///
/// Condition = false
///
/// Producer DOES NOT wait.
///
///
/// ============================================================================================
/// STEP 4 : Producer produces data
/// ============================================================================================
///
/// data = 1
///
/// flag = true
///
/// Queue becomes
///
/// --------------------
/// data = 1
/// flag = true
/// --------------------
///
/// Meaning:
/// --------
/// Queue now contains data.
///
///
/// ============================================================================================
/// STEP 5 : Producer calls notify()
/// ============================================================================================
///
/// notify()
///
/// Currently
///
/// No thread is waiting.
///
/// Therefore
///
/// notify()
///
/// ↓
///
/// Nothing happens.
///
///
/// ============================================================================================
/// STEP 6 : Producer exits produce()
/// ============================================================================================
///
/// Producer
///
/// ↓
///
/// Leaves synchronized method
///
/// ↓
///
/// Automatically releases Queue Lock
///
///
/// ============================================================================================
/// STEP 7 : Scheduler selects Consumer
/// ============================================================================================
///
/// Consumer
///
/// ↓
///
/// Acquire Queue Lock
///
/// ↓
///
/// Checks
///
/// if(flag == false)
///
/// Current value
///
/// flag = true
///
/// Condition = false
///
/// Consumer DOES NOT wait.
///
///
/// ============================================================================================
/// STEP 8 : Consumer consumes data
/// ============================================================================================
///
/// Prints
///
/// I have consumed data 1
///
/// flag = false
///
/// Queue becomes
///
/// --------------------
/// data = 1
/// flag = false
/// --------------------
///
/// Meaning:
/// --------
/// Queue becomes EMPTY again.
///
///
/// ============================================================================================
/// STEP 9 : Consumer calls notify()
/// ============================================================================================
///
/// notify()
///
/// Currently
///
/// No thread is waiting.
///
/// Therefore
///
/// Nothing happens.
///
///
/// ============================================================================================
/// STEP 10 : Consumer exits consume()
/// ============================================================================================
///
/// Consumer
///
/// ↓
///
/// Leaves synchronized method
///
/// ↓
///
/// Automatically releases Queue Lock
///
///
/// ============================================================================================
/// SECOND ITERATION
/// ============================================================================================
///
/// Producer enters again.
///
/// Acquire Lock
///
/// ↓
///
/// flag == false
///
/// ↓
///
/// Produce next data
///
/// ↓
///
/// data = 2
///
/// ↓
///
/// flag = true
///
/// ↓
///
/// notify()
///
/// ↓
///
/// Release Lock
///
///
/// Consumer enters
///
/// ↓
///
/// Acquire Lock
///
/// ↓
///
/// flag == true
///
/// ↓
///
/// Consume data
///
/// ↓
///
/// flag = false
///
/// ↓
///
/// notify()
///
/// ↓
///
/// Release Lock
///
///
/// This cycle continues...
///
///
/// ============================================================================================
/// WHEN Producer becomes faster
/// ============================================================================================
///
/// Suppose Producer produces data.
///
/// Queue
///
/// flag = true
///
/// Producer immediately enters produce() again.
///
/// Checks
///
/// if(flag == true)
///
/// Condition becomes TRUE.
///
/// Therefore
///
/// Producer executes
///
/// wait();
///
///
/// ============================================================================================
/// WHAT wait() DOES
/// ============================================================================================
///
/// Producer
///
/// Acquire Lock
///
/// ↓
///
/// wait()
///
/// ↓
///
/// Releases Queue Lock
///
/// ↓
///
/// Enters WAITING State
///
/// Producer is now sleeping.
///
/// Producer CANNOT continue until another thread wakes it.
///
///
/// ============================================================================================
/// Scheduler now selects Consumer
/// ============================================================================================
///
/// Consumer
///
/// ↓
///
/// Acquire Queue Lock
///
/// ↓
///
/// Consumes Data
///
/// ↓
///
/// flag = false
///
/// ↓
///
/// notify()
///
/// ↓
///
/// Producer becomes RUNNABLE
///
/// (NOT RUNNING)
///
///
/// Important:
/// ----------
/// notify() DOES NOT immediately execute Producer.
///
/// Producer only becomes RUNNABLE.
///
/// Consumer STILL owns the lock.
///
///
/// ============================================================================================
/// Consumer exits
/// ============================================================================================
///
/// Consumer
///
/// ↓
///
/// Leaves synchronized block
///
/// ↓
///
/// Releases Queue Lock
///
///
/// Now
///
/// Producer acquires Queue Lock again
///
/// ↓
///
/// Changes from RUNNABLE
///
/// ↓
///
/// RUNNING
///
/// ↓
///
/// Continues execution after wait()
///
///
/// ============================================================================================
/// Similarly if Consumer comes first
/// ============================================================================================
///
/// Consumer enters consume()
///
/// ↓
///
/// flag == false
///
/// ↓
///
/// Queue is empty
///
/// ↓
///
/// Consumer executes wait()
///
/// ↓
///
/// Releases Queue Lock
///
/// ↓
///
/// WAITING
///
///
/// Producer enters
///
/// ↓
///
/// Produces Data
///
/// ↓
///
/// flag = true
///
/// ↓
///
/// notify()
///
/// ↓
///
/// Consumer becomes RUNNABLE
///
/// ↓
///
/// Producer releases Queue Lock
///
/// ↓
///
/// Consumer acquires Queue Lock
///
/// ↓
///
/// Consumes Data
///
///
/// ============================================================================================
/// Thread State Flow
/// ============================================================================================
///
/// Producer
///
/// RUNNABLE
///     │
/// Scheduler
///     │
/// RUNNING
///     │
/// Acquire Lock
///     │
/// Produce Data
///     │
/// wait()
///     │
/// Release Lock
///     │
/// WAITING
///     │
/// notify()
///     │
/// RUNNABLE
///     │
/// Scheduler
///     │
/// RUNNING
///
///
/// Consumer
///
/// RUNNABLE
///     │
/// Scheduler
///     │
/// RUNNING
///     │
/// Acquire Lock
///     │
/// Consume Data
///     │
/// wait()
///     │
/// Release Lock
///     │
/// WAITING
///     │
/// notify()
///     │
/// RUNNABLE
///     │
/// Scheduler
///     │
/// RUNNING
///
///
/// ============================================================================================
/// Important Notes
/// ============================================================================================
///
/// • wait() belongs to Object class.
/// • notify() belongs to Object class.
/// • Both must be called inside synchronized methods or synchronized blocks.
/// • wait() releases the object's lock.
/// • notify() wakes ONE waiting thread.
/// • notifyAll() wakes ALL waiting threads.
/// • notify() only changes WAITING → RUNNABLE.
/// • The Scheduler decides when the awakened thread actually runs.
/// • The awakened thread must again acquire the object's lock before continuing.
/// • Leaving a synchronized method automatically releases the object's lock.
///
///
/// ============================================================================================
/// Memory Trick
/// ============================================================================================
///
/// Producer
///     │
/// Produces Data
///     │
/// Queue Full?
///     │
/// Yes
///     │
/// wait()
///     │
/// Sleeping
///     │
/// Consumer consumes data
///     │
/// notify()
///     │
/// Producer wakes up
///
///
/// Consumer
///     │
/// Queue Empty?
///     │
/// Yes
///     │
/// wait()
///     │
/// Sleeping
///     │
/// Producer produces data
///     │
/// notify()
///     │
/// Consumer wakes up