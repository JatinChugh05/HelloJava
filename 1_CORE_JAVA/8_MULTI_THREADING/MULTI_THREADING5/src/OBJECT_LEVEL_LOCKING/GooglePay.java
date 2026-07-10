package OBJECT_LEVEL_LOCKING;

/// ------------------- Use that class for deposit purpose ---------------------- ///

public class GooglePay extends Thread{

    private HSBC_BANK bank;

    public GooglePay(HSBC_BANK bank){
        this.bank = bank;
    }

    @Override
    public void run(){
        System.out.println("Deposit");
        bank.deposit(4000);
    }

}
