package CLASS_LEVEL_LOCKING;


class GooglePay extends Thread{

    @Override
    public void run(){
        System.out.println("Deposit");
        HSBC_BANK.deposit(4000);
    }

}