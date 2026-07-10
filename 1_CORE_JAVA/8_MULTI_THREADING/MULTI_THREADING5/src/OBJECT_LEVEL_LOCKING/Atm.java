package OBJECT_LEVEL_LOCKING;

/// ------------------- Use that class for Withdrawal purpose ---------------------- ///
public class Atm extends Thread{

    private HSBC_BANK bank;

    public Atm(HSBC_BANK bank){
        this.bank = bank;
    }

    @Override
    public void run(){
        System.out.println("Withdrawal");
        bank.withdrawal(4000);
    }

}
