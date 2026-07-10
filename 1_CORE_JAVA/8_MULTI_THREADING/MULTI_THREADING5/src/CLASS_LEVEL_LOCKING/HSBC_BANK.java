package CLASS_LEVEL_LOCKING;

public class HSBC_BANK {


    static int  accountBal = 4000;

    synchronized static public void withdrawal(int withdrawal){
        accountBal = accountBal - withdrawal;
    }

    synchronized static public void deposit(int deposit){
        accountBal = accountBal + deposit;
    }

    synchronized static public void checkBalance(){
        System.out.println("The Balance in the account is:"+ accountBal);
    }

}

