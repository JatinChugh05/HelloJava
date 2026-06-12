public class OOPS6_2 {

    public static void main(String[] args) {

        // ----------------TERNARY OPERATOR----------------//

        int n1 = 22;
        int n2 = 44;
        int n3 = 26;


        // now using ternary operator

        int res = (n1 > n2) ? (n1 > n3 ? n1 : n3) : (n2 > n3 ? n2 : n3);
        System.out.println("greater digit is:" +res);
    }
}
