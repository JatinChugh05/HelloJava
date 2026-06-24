public class STRINGS2_1 {

    public static void main(String[] args) {

        /// ==> directly writing like that the object String is created in SCP(String constant pool) within the
        ///     heap area where the duplicates are not allowed

        /// ==> here (==) operator compares whether both the str1 and str2 pointing to same address or different

        String str1 = "Telusko";
        String str2 = "Telusko";
        System.out.println(str1 == str2);

        /// ==> instead of writing directly if we use new keyword then the two different objects will be
        ///     created in the heap area and both objects have different address,doesn't matter whether they
        ///     have the same data or not , because now there are different objects

        String str3 = new String("Telusko");
        String str4 = new String("Telusko");
        System.out.println(str3 == str4);

        /// we can also use the equals() method to check whether the two strings have the same data or not
        /// here that equals method is present in the object class and gets overridden in the String class
        /// that's why it compares the actual content present, otherwise in the object class it is coded to
        /// compare the address just like the '==' operator.

        System.out.println(str1.equals(str2));
        System.out.println(str3.equals(str4));

        /// now suppose we have strings
        String str5 = "Telusko";
        String str6 = "telusko";
        System.out.println(str5.equals(str6));
        System.out.println(str5 == str6);
        System.out.println(str5.equalsIgnoreCase(str6)); // here now it will ignore the case senstivity and return T

    }
}
