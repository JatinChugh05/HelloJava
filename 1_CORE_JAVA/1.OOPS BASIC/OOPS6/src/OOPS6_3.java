
//Wrapper Classes - A wrapper class is a class that wraps (encapsulates) a primitive data type into an object.
// for eg we can convert int b; into Integer b means this b is now not just a storage location only it
// is now object,it can have its methods as well.
// by this we can make our program 100% object-oriented by converting primitives data type into objects.

public class OOPS6_3 {

    static void main(String[] args) {

        // BOXING - Boxing is the process of converting a primitive data type into its corresponding wrapper
        // class object.

        //Auto Boxing - automatically boxing will occur by the java compiler
        Integer n1 = 5;
        System.out.println(n1);

        // internally java compiler does something like that

        int n2 = 6;
        Integer n3 = Integer.valueOf(n2);
        System.out.println(n3);

        // Unboxing -Unboxing is the process of converting a wrapper object into its corresponding primitive data type.

        Integer n4 = 8;
        // now we have to do unboxing of n4 wrapper class object
        // Auto unboxing
        int n5 = n4;
        System.out.println(n5);

        // But internally java complier does unboxing like that
        Integer n6 = 9;
        int n7 = n6.intValue();
        System.out.println(n7);

    }

}
