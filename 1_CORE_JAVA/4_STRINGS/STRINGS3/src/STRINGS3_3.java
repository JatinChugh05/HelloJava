public class STRINGS3_3 {

    public static void main(String[] args) {

        /// now if we talk about the initial capacity of the string builder object

        StringBuilder str = new StringBuilder();
        System.out.println(str.capacity());

        str.append("Sachin");
        str.append("Tendulkar India");
        System.out.println(str);

        /// so if we exceed the capacity limit then the
        /// ==> Formula = old capacity * 2 + 2; for eg here new capactiy = 16 * 2 + 2 = 34
        System.out.println(str.capacity() );

        /// instead of wasting that space like in the above example
        System.out.println(str.length());//21 means we are wasting the other remaining space that is 34-21
        /// so to avoid that wasting we can use the method trim to size to avoid that wasting
        str.trimToSize();
        System.out.println(str.length() );
    }
}
