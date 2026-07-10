package CLASS_LEVEL_LOCKING;


public class LaunchOLL {

    public static void main(String[] args) {


        Atm atm = new Atm();
        atm.setName("ATM Thread ");

        GooglePay gpay = new GooglePay();
        gpay.setName("GPAY Thread");

        PhonePay ppay = new PhonePay();
        ppay.setName("Phonepay Thread");

        atm.start();
        gpay.start();
        ppay.start();

    }
}
