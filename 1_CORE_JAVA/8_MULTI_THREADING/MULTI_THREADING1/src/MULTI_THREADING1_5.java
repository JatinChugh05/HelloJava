import java.util.Scanner;

/// In the previous example we have different threads for different tasks, they all have also different run methods as well
/// But,in this example we have different threads for different tasks,but all have the same run method to executes


class Alpha2 implements Runnable{

    /// to decide the task of the thread created we have to define its task under the run method
    @Override
    public void run(){
        String name = Thread.currentThread().getName();
        if(name.equals("BANK")){
            Banking();
        }
        else if (name.equals("STAR")) {
            PrintStars();
        }
        else{
            focus();
        }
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


    public void PrintStars() {
        System.out.println("Printing Activity Started");
        for(int i=0;i<=4;i++){
            System.out.println("**");
            try {
                Thread.sleep(3000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("Printing Activity Terminated");
        System.out.println("***************************");
    }

    public void focus()  {
        System.out.println("Printing Important Message Started");
        for(int i=0;i<=4;i++){
            System.out.println("Focus is the key");
            try {
                Thread.sleep(3000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("Printing Important Message Terminated");
        System.out.println("***************************");
    }
}

public class MULTI_THREADING1_5 {

    public static void main(String[] args) throws InterruptedException {



        /// to overcome the previous problem we can create different classes for the execution of different activities

        System.out.println("Application Started.....");

        Alpha2 a = new Alpha2();

        Thread t1 = new Thread(a); /// that task is inside the run method and that run method is inside the Object 'a'
        Thread t2 = new Thread(a);
        Thread t3 = new Thread(a);

        t1.setName("BANK");
        t2.setName("STAR");
        t3.setName("FOCUS");

        /// to make our thread live we should give it to the Thread Scheduler
        t1.start();
        t2.start();
        t3.start();

        System.out.println("Application Terminated......");
    }
}

