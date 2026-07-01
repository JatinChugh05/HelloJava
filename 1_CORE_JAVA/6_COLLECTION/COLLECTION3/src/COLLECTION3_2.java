import java.util.ArrayList;
import java.util.Iterator;

/// --------------------- Iterator for Accessing the Collections ------------------- ///

public class COLLECTION3_2 {

    public static void main(String[] args) {


        ArrayList al1 = new ArrayList();
        al1.add(100);
        al1.add(200);
        al1.add(145);
        al1.add(255);
        al1.add(195);

        /// we can access it by using the iterator

        Iterator it = al1.iterator(); /// check while the collection has next object or not
        while (it.hasNext()){
            System.out.println(it.next()); /// the cursor will go to the next element and prints
        }


        /// Structural Modification - trying to disturb the collection while accessing it
        /// But here if there occured a concurrent modification or structural modification then for loop doesn't
        /// get to know what is happening and we have to stop the loop manually .

        /// if here we loop the same arraylist by for loop and do structural modification then this will happen

//        for (int i=0;i< al1.size();i++){
//
//            Integer data = (Integer) al1.get(i);
//            System.out.println(data);
//            al1.add(44);

        /// but similarly if we loop through iterator then it will through exception instead of running infinity

        /// it will throw this exception
        ///    in thread "main" java.util.ConcurrentModificationException
        /// 	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        /// 	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        /// 	at COLLECTION3_2.main(COLLECTION3_2.java:42)

        /// A Fail-Fast iterator immediately throws an exception if the collection is modified while it is being iterated.

        Iterator itr = al1.iterator(); /// check while the collection has next object or not
        while (itr.hasNext()){
            System.out.println(itr.next()); /// the cursor will go to the next element and prints
            al1.add(44);
        }
    }


    /// 1. Fail-Fast Iterator 🚨
    /// A Fail-Fast iterator immediately throws an exception if the collection is modified while it is being iterated.
    /// Example:

    /// ArrayList<Integer> al = new ArrayList<>();
    ///
    /// al.add(10);
    /// al.add(20);
    /// al.add(30);
    ///
    /// Iterator<Integer> it = al.iterator();
    ///
    /// while (it.hasNext()) {
    ///     Integer x = it.next();
    ///
    ///     if (x == 20) {
    ///         al.add(40);      // ❌ Modifying collection
    ///     }
    /// }
    /// Output: ConcurrentModificationException
    /// Why?
    /// The iterator says: "Someone changed my collection while I was reading it. I won't continue.
    /// Hence the name Fail-Fast.


    /// 2. Fail-Safe Iterator ✅
    /// A Fail-Safe iterator does not throw ConcurrentModificationException.
    /// Instead, it works on a copy (snapshot) of the collection.
    /// Example:

    /// CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
    ///
    /// list.add(10);
    /// list.add(20);
    /// list.add(30);
    ///
    /// for (Integer x : list) {
    ///     if (x == 20) {
    ///         list.add(40);   // ✅ No exception
    ///     }
    /// }

    /// Output: 10 20 30
    /// The 40 is added to the actual list, but the loop is still reading the old copy.

    /// ➡️ Fail-Fast
    /// Easy Analogy 📖
    /// Fail-Fast => Imagine you're reading a newspaper.
    /// Someone changes the newspaper while you're reading.
    /// You get angry and stop reading.

    /// ➡️ Fail-Safe
    /// Someone gives you a photocopy of the newspaper.
    /// Even if the original newspaper changes, your photocopy doesn't.
    /// You keep reading without any problem.

    /// Which collections are Fail-Fast?
    /// Most collections:
    /// ArrayList,LinkedList,HashSet,HashVector.
    /// Their iterators are Fail-Fast.

    /// Which collections are Fail-Safe?
    /// Collections from the java.util.concurrent package, such as:

    /// CopyOnWriteArrayList
    /// ConcurrentHashMap

    /// Their iterators are Fail-Safe.
}
