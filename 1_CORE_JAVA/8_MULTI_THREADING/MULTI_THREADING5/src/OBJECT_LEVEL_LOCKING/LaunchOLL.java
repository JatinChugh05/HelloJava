package OBJECT_LEVEL_LOCKING;

public class LaunchOLL {


    public static void main(String[] args) {

        HSBC_BANK bank1 = new HSBC_BANK(4000);

        Atm atm = new Atm(bank1);
        atm.setName("ATM Thread ");

        GooglePay gpay = new GooglePay(bank1);
        gpay.setName("GPAY Thread");

        PhonePay ppay = new PhonePay(bank1);
        ppay.setName("Phonepay Thread");

        atm.start();
        gpay.start();
        ppay.start();

    }
}
