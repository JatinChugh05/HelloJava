import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/**
 *                    Map (Interface)
 *                          │
 *         ┌────────────────┼────────────────┐
 *         │                │                │
 *    HashMap(Class)   SortedMap(Interface)  Hashtable(Class)
 *         │                │
 *         │           NavigableMap(Interface)
 *         │                │
 *   LinkedHashMap(Class)  TreeMap(Class)
 *
 */


class Telusko{

    private int id;
    private String Coursename;

    public Telusko(int id, String Coursename) {
        this.id = id;
        this.Coursename = Coursename;
    }

    @Override
    public String toString() {
        return "Telusko{" +
                "id=" + id +
                ", Coursename='" + Coursename + '\'' +
                '}';
    }


}

public class COLLECTION6_1 {

    public static void main(String[] args) {

        HashMap hm1 = new HashMap<>();
        hm1.put(1,"Java"); /// here (key,value) are Objects so they can be of any type,int,str,class etc
        hm1.put(2,"Spring Boot");
        hm1.put(3,"Microservices");
        System.out.println(hm1);
        System.out.println("************************");

        /// see here even we can add the Object of any type

//        Telusko t = new Telusko(5,"JDBC");
//        HashMap hm2 = new HashMap();
//        hm2.put(t,"Java"); /// see her (key -> t(Object of Telusko Type) , value -> Java(String type object))
//
//        hm2.put(4,"Microservices");
//        hm2.put(4,"Microservices"); /// in output the Microservice will be displayed only one time because
//        System.out.println(hm2);    /// key must be unique but value need not to be umique.
//        hm2.put(5,"Microservices"); /// now that will show because now key is changed
//        hm2.put(null,"Jatin");      /// see the key can be null
//        hm2.put(1,null);      /// see the value can be null as well
//        System.out.println(hm2); /// no order of insertion

        /// ------------------- linked Hashmap --------------------- ///
        /// everything else is same and order of insertion is maintained
//        Telusko t = new Telusko(5,"JDBC");
//        LinkedHashMap hm2 = new LinkedHashMap();
//        hm2.put(t,"Java"); /// see her (key -> t(Object of Telusko Type) , value -> Java(String type object))
//
//        hm2.put(4,"Microservices");
//        hm2.put(4,"Microservices"); /// in output the Microservice will be displayed only one time because
//        System.out.println(hm2);    /// key must be unique but value need not to be umique.
//        hm2.put(5,"Microservices"); /// now that will show because now key is changed
//        hm2.put(null,"Jatin");      /// see the key can be null
//        hm2.put(1,null);      /// see the value can be null as well
//        System.out.println(hm2);

        /// we can also use generics here as well

//        HashMap<Integer,String> hm2 = new HashMap<>();
//        hm2.put(1,"Java");
//        hm2.put(2,"SpringBoot");
//        hm2.put(3,"Microservices");
////        hm2.put(1,1);// ce
//        System.out.println(hm2);


        /// ------------------------- HashTable ------------------------ ///

//        Hashtable ht  = new Hashtable<>();
//        ht.put(1,"Alien");
//        ht.put(2,"Alien");
////        ht.put(null,"Java"); /// key and value can't be null
////        ht.put("SpringBoot",null);
//        System.out.println(ht);

        /// ------------------------- TreeMap ------------------------ ///

        TreeMap tm = new TreeMap<>();
        tm.put(3,"Hibernate");
        tm.put(2,"Java");
        System.out.println(tm); /// it gives output in sorted order according to the key
//        tm.put(null,"Microservices");/// key cant be null
        tm.put(4,null); /// but the value can be null here
        System.out.println(tm);


    }
}
