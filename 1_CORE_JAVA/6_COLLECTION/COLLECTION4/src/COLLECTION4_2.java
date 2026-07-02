import java.util.ArrayList;

public class COLLECTION4_2 {

    public static void main(String[] args) {

        /// we can avoid this problem by mentioning the type of data during the declaration of collections
        /// so by this we can even ensure the type-safety

        ArrayList <String> al = new ArrayList<>();

        al.add("Java");
        al.add("SpringBoot");
        al.add("Microservices");
//        al.add(45);/// now see here compiler will throw error because we put string here instead of int

        for(String s : al){
            System.out.println(s);
        }
    }
}
