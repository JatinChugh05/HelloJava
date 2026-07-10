package OBJECT_LEVEL_LOCKING;

/// ------------------- Use that class for Balance check purpose ---------------------- ///
public class PhonePay extends  Thread{

    private HSBC_BANK bank;

    public PhonePay(HSBC_BANK bank){
        this.bank = bank;
    }

    @Override
    public void run(){
        System.out.println("Balance Checking");
        bank.checkBalance();
    }
}
