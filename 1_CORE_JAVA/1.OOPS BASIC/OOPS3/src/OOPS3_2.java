public class OOPS3_2 {
    // ---------------------------------METHOD OVERLOADING---------------------------------//
    // in general the JVM will call the main function with string args as a parameter
    // But we can also overload the main function by using different parameters

    public static void main(String[] args) {
        System.out.println("main method with string of args[]");

        // in general first we have to call the main function with string arg as a parameter,but we can call
        // the other main function within this main function

        // calling main function with INT Argument
        main(2);

        // calling main function with Str,int as parameter
        main("jatin",20);
    }

    public static void main(int args) {
        System.out.println("main method with int of args[]");
    }

    public static void main(int[] args) {
        System.out.println("main method with string of args[]");
    }

    public static void main(String name,int age) {
        System.out.println("main method with string of args[]");
    }

}
