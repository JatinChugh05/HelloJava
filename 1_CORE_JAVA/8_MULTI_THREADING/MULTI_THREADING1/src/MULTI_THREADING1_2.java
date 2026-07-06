import java.util.Scanner;

public class MULTI_THREADING1_2 {

    public static void main(String[] args) throws InterruptedException {

        /// Here, is the problem of single threading programming ,here we have only main thread to execute our program
        /// suppose if someone takes time for i/o operation then it will waste the CPU cycles because till that time
        /// main thread has not reached the other activities in the process,they have to wait for long time, and
        /// executes only when their turn comes after the banking activity terminates

        System.out.println("Application Started.....");

        System.out.println("Banking Activity Started");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the userNo:");
        int userNo = sc.nextInt();
        System.out.println("Enter the pass:");
        int pass = sc.nextInt();
        System.out.println("Collect your cash");
        System.out.println("Application Terminated.....");
        System.out.println("***************************");

        System.out.println("Printing Activity Started");
        for(int i=0;i<=4;i++){
            System.out.println("**");
            Thread.sleep(3000);
        }
        System.out.println("Printing Activity Terminated");
        System.out.println("***************************");

        System.out.println("Printing Important Message Started");
        for(int i=0;i<=4;i++){
            System.out.println("Focus is the key");
            Thread.sleep(3000);
        }
        System.out.println("Printing Important Message Terminated");
        System.out.println("***************************");

        System.out.println("Application Terminated");
    }
}
