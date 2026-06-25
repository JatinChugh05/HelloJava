/// --------------------- MUTTABLE STRINGS ----------------------- ///

public class STRINGS3_2 {

    public static void main(String[] args) {

        /// ==> So to create a mutable string which can be changed anytime,
        ///     like the same string object can grow or shrink.

        /// ==> And to create that we always have to use the 'new' keyword
        ///     and can create with the help of string buffer or string builder

        StringBuffer str = new StringBuffer("Telusko");
        System.out.println(str);
        /// this Appends == concatenation
        /// so here no new string object is formed during concatenation the old object itself changes
        str.append(" Alien");
        System.out.println(str);
        /// we can easy concatenate any data type in muttable strings

        str.append(" "+true);
        str.append(" "+45.225);
        System.out.println(str);

    }
}
