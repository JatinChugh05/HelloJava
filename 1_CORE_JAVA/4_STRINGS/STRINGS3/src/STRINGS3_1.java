public class STRINGS3_1 {

    public static void main(String[] args) {

        /// ==> compareto() method will compare the two strings character by character
        ///     (like lexicographical order) on the basis of the ASCII values

        ///  Returns:
        /// ==> 0 → Strings are equal
        /// ==> Positive value → First string is greater
        /// ==> Negative value → First string is smaller

        String s1 = "SACHIN";
        String s2 = "SACHIN";
        int res = s1.compareTo(s2);
        System.out.println(res);

        /// similarly here if the First string is greater

        String s3 = "VIRAT";
        String s4 = "DHONI";
        int res1 = s3.compareTo(s4);
        System.out.println(res1); // here +18 comes because V = 86 and D = 68 so 86-68 = +18 means s3 is greater

        /// now if we compare s4 with s3 then the result will be -18 because 68-78 = -18 means s4 is smaller

        int res2 = s4.compareTo(s3); 
        System.out.println(res2);

        /// now we will discuss one another method that is Split

        String s5 = "Raja Ram Mohan Roy";

        // to use the split method first we have to convert that to string of array

        String [] str = s5.split("a");/// means wherever it finds 'a' it splits from here and add it to array
        System.out.println(str.length);
        /// like that we can check also after split,in which index we have the particular character
        System.out.println(str[0]);
        System.out.println(str[1]);
        System.out.println(str[2]);
        System.out.println(str[3]);
        System.out.println(str[4]);
        for(String s : str){
            System.out.print(s);
        }
        System.out.println();

        /// we can also trim the starting space (leading space) and the last space (trailing space).

        String s6 = "   Raja Ram Mohan Roy  ";
        System.out.println(s6.trim());
    }
}
