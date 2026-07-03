import java.util.ArrayList;
import java.util.Collections;

public class COLLECTION5_1 {

    public static void main(String[] args) {

        /// Just like the Arrays Utility class we have also that one in Collection which is Collections

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(100);
        list1.add(150);
        list1.add(50);
        list1.add(250);
        list1.add(10);
        list1.add(25);
        System.out.println(list1);
        Collections.sort(list1);   /// this is how we can use that Collection Utility class for different collection types
        System.out.println("*************************");

        /// similarly we can have string type of arraylist as well

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Telusko");
        list2.add("Java");
        list2.add("aliens");
        list2.add("SpringBoot");
        System.out.println(list2);
        Collections.sort(list2);
    }

}
