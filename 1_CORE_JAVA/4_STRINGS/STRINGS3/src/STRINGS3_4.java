public class STRINGS3_4 {

    public static void main(String[] args) {




        StringBuilder str1 = new StringBuilder("Jatin");
        /// see here the capacity is 21 not 16 because if we don't add the data using append and directly
        /// write it during the creation then it will grow like ==> oldcapacity + added string length => 16+5 = 21
        System.out.println(str1.capacity());

        ///  here that equals method is present in the object class and didn't get  overridden in the String builder
        ///  class that's why it compares the address just like the '==' operator does in mutable strings and doesn't
        ///   compare the actual content present in the String Builder object

        StringBuilder str2 = new StringBuilder("Sachin");
        StringBuilder str3 = new StringBuilder("Sachin");
        System.out.println(str2.equals(str3));/// false -> because both are duplicates and are different objects



    }
}
