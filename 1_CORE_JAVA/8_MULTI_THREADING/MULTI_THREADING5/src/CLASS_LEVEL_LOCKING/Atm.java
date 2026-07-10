package CLASS_LEVEL_LOCKING;


public class Atm  extends Thread{

    @Override
    public void run(){
        System.out.println("Withdrawal");
        HSBC_BANK.withdrawal(4000);
    }

}
