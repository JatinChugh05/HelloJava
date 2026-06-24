

public class STRINGS2_2 {

    public static void main(String[] args) {

        ///==> immutability - means that we can't change the string value once if its initialized , but later
        ///    if we concatenate any other string then the same string will not shrink or grow but a completely
        ///    different string object will be created for that in the memory.

        String s1 = "Telusko";
        System.out.println(s1);

///       concat(), substring(), replace(), etc. → create new String objects in the heap.
///       intern() → moves/links a String to the SCP.
///       these mentioned above 2 points happens in the case of the runtime concatenation

        s1 = s1.concat(" Alien"); /// here we have now assigned the different address after concatenation
        System.out.println(s1);

        /// we can also concatenate using the '+' operator

        String s2 = "Telusko "; ///in scp
        String s3 = s2.concat("Alien"); /// in heap
        String s4 = s2 + s3; /// in heap,because whenever we use references in concat the object will be created in heap.

        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        /// but if we do concat without the references then at the compile time the object will be created in SCP

        String s5 = "Jatin" + "Chugh"; /// in SCP because we don't use references to concat two strings

        /// now see one more thing if we concatenate after the string then it will become string also

        String s6 = "Jatin" +58+558+45;
        System.out.println(s6);

        /// but if we concatenate before ,then the summation will occur ,and then it will become string and concatenates

        String s7 = 5+4+4+"Jatin";
        System.out.println(s7);

    }
}
