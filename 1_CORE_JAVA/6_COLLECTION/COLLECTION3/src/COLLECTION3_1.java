import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;

public class COLLECTION3_1 {

    public static void main(String[] args) {

        /// ---------------------------- Hashset ---------------------- ///

        /// here duplicates are not allowed
        /// doesn't display the data in inserted order
        /// internally use hash function and hash buckets to stores the data and works on O(1)
        /// if the load factor beyond 75% then it will increase it space by 75%

        HashSet hs = new HashSet();

        hs.add(100);
        hs.add(50);
        hs.add(150);
        hs.add(25);
        hs.add(75);
        hs.add(125);
        hs.add(175);
        System.out.println(hs);


        /// ----------------------- LinkHashset --------------------------- ///
        /// it's basically a linked list implemented with hashing
        /// maintains insertion order

        LinkedHashSet lhs = new LinkedHashSet();
        lhs.add(100);
        lhs.add(50);
        lhs.add(150);
        lhs.add(25);
        lhs.add(75);
        lhs.add(125);
        lhs.add(175);
        System.out.println(lhs);

        /// in collections everything is stored in the form of OBJECTS

        ArrayList al1 = new ArrayList();
        al1.add(100);
        al1.add(200);
        al1.add(44);
        al1.add(89);
        al1.add(56);

        /// now to access that

        for(int i=0;i<al1.size();i++){
            System.out.println(al1.get(i));
        }
        ///  we can also do it like that
        for(Object o : al1){              /// use object type because elements are stored as objects in collection
            System.out.println(o);
        }

    }
}