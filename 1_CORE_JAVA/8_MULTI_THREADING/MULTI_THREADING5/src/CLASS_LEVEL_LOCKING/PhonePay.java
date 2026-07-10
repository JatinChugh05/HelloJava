package CLASS_LEVEL_LOCKING;

public class PhonePay extends Thread {


    @Override
    public void run(){
        System.out.println("Balance Checking");
        HSBC_BANK.checkBalance();
    }
}
