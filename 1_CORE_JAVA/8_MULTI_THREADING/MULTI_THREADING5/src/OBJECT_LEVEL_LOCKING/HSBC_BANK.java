package OBJECT_LEVEL_LOCKING;

public class HSBC_BANK {

    /// so this is object level locking because at a single time only one thread can acquire the lock at the HSBC bank1
    ///  object, even there are different threads for different tasks , but the thing is all the threads requires the same
    /// object at a time to execute,so by synchronized keyword we avoid that so the lock can be only taken by any of the
    /// 3 objects

    int accountBal;

    public HSBC_BANK(int accountBal){
        this.accountBal = accountBal;
    }

    synchronized public void withdrawal(int withdrawal){
        accountBal = accountBal - withdrawal;
    }

    synchronized public void deposit(int deposit){
        accountBal = accountBal + deposit;
    }

    synchronized public void checkBalance(){
        System.out.println("The Balance in the account is:"+ accountBal);
    }


}
