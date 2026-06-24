public class STRINGS2_3 {

    public static void main(String[] args) {

        /// some predefined methods

        String str = "RajaRamMohanRoy";
        System.out.println(str.length());
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        System.out.println(str.substring(4,12));
        System.out.println(str.substring(4));

        /// we can also convert the string to array

       char[] ch =  str.toCharArray();
       /// we can print also
        for(char c : ch){
            System.out.print(c +" ");
        }
        System.out.println( );

        // we also have some other methods as well

        System.out.println(str.charAt(4));
        System.out.println(str.contains("Mohan"));
        System.out.println(str.startsWith("Raj"));
        System.out.println(str.indexOf("a"));
        System.out.println(str.lastIndexOf("a"));
    }
}
