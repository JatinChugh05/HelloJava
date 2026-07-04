import java.util.*;

interface Alpha{

    interface Beta{
        static void disp(){
            System.out.println("Static method of inner interface");
        }
    }
}

public class COLLECTION6_2 {

    public static void main(String[] args) {

        /// we can't directly access the inner interface but we can do it like that

//        Alpha.Beta.disp();

        HashMap<Integer,String> hm1 = new HashMap<>();
        hm1.put(1,"Java");///  Entry is interface --> inside the Map interface
        hm1.put(2,"DSA");
        hm1.put(3,"C++");
        System.out.println(hm1);

        String data = hm1.get(3);
        System.out.println(data);
        System.out.println("**********************");

        /// now to get all values at a time

        Collection<String> values = hm1.values();
        Iterator<String> itr1 = values.iterator();
        while (itr1.hasNext()){
            System.out.println(itr1.next());
        }
        System.out.println("***********************");

        /// now to get all the keys at a time

        Collection<Integer> keySet = hm1.keySet();
        Iterator<Integer> itr2 = keySet.iterator();
        while (itr2.hasNext()){
            System.out.println(itr2.next());
        }
        System.out.println("***********************");

        /// now what if we want the entry

       Set entrySet =  hm1.entrySet();
       Iterator itr3 = entrySet.iterator();
        while (itr3.hasNext()){

             Map.Entry pair = (Map.Entry) itr3.next();
             System.out.println(" key:"+ pair.getKey() + "  Value:"+ pair.getValue());
        }
    }
}


/// ```java
/// /*
/// ==================== HashMap entrySet() Complete Notes ====================
///
/// 1. A HashMap stores data as key-value pairs.
///
///        1 -> Java
///        2 -> DSA
///        3 -> C++
///
/// 2. What is Map.Entry?
///
///    - Map.Entry is a nested interface inside the Map interface.
///    - It represents ONE key-value pair of a Map.
///    - It provides methods such as:
///          getKey()
///          getValue()
///          setValue()
///
///    Think of one Entry object as:
///
///        Entry
///        -------------------
///        key   = 1
///        value = Java
///
/// 3. Who creates Entry objects?
///
///    - We NEVER create Map.Entry objects ourselves because it is an interface.
///    - HashMap internally creates its own objects (Node objects) which
///      implement the Map.Entry interface.
///
///    Conceptually:
///
///        HashMap
///           │
///           ├── Entry(key=1, value=Java)
///           ├── Entry(key=2, value=DSA)
///           └── Entry(key=3, value=C++)
///
/// 4. keySet()
///
///        Set<Integer> keys = hm1.keySet();
///
///    - Returns all the keys.
///    - Return type is Set because keys in a HashMap are always unique.
///
/// 5. values()
///
///        Collection<String> values = hm1.values();
///
///    - Returns all the values.
///    - Return type is Collection because values can contain duplicates.
///
/// 6. entrySet()
///
///        Set<Map.Entry<Integer,String>> entries = hm1.entrySet();
///
///    - Returns a Set containing all Entry objects.
///    - Each Entry object contains BOTH the key and the value.
///    - Return type is Set because each Entry is unique (keys are unique).
///
/// 7. Iterator on entrySet()
///
///        Iterator<Map.Entry<Integer,String>> itr = entries.iterator();
///
///    Each call to
///
///        itr.next()
///
///    returns ONE Map.Entry object.
///
///    Example:
///
///        Entry
///        ----------------
///        key = 1
///        value = Java
///
/// 8. Accessing key and value
///
///        Map.Entry<Integer,String> pair = itr.next();
///
///        pair.getKey();     // returns 1
///        pair.getValue();   // returns "Java"
///
/// 9. Why was downcasting required in my code?
///
///    I wrote:
///
///        Set entrySet = hm1.entrySet();
///        Iterator itr = entrySet.iterator();
///
///    These are RAW TYPES.
///
///    Because of raw types, Java loses the generic information.
///
///    So,
///
///        itr.next()
///
///    is treated as returning an Object.
///
///    Therefore I had to write:
///
///        Map.Entry pair = (Map.Entry) itr.next();
///
///    to tell Java that the Object is actually a Map.Entry.
///
/// 10. Correct (Generic) way
///
///        Set<Map.Entry<Integer,String>> entrySet = hm1.entrySet();
///
///        Iterator<Map.Entry<Integer,String>> itr =
///                entrySet.iterator();
///
///        while (itr.hasNext()) {
///
///            Map.Entry<Integer,String> pair = itr.next();
///
///            System.out.println(pair.getKey());
///            System.out.println(pair.getValue());
///        }
///
///    Here no downcasting is required because the compiler already
///    knows that next() returns a Map.Entry<Integer,String>.
///
/// ========================= One-Line Summary =========================
///
/// HashMap stores data as key-value pairs. Each key-value pair is
/// represented internally by an object implementing Map.Entry.
/// entrySet() returns a Set of these Entry objects, and the Iterator
/// returns one Entry object at a time. If raw types are used,
/// next() returns Object, so downcasting is required. If generics
/// are used, no downcasting is needed.
///
/// ===================================================================
/// */
/// ```