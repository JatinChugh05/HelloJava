/// ------------------------------- Fail Safe ---------------------------- ///

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class COLLECTION3_3 {

    public static void main(String[] args) {

        /// to avoid these exception due to concurrent modification we have special classes for that is - CopyOnWrite

        CopyOnWriteArrayList al1 = new CopyOnWriteArrayList();
        al1.add(100);
        al1.add(200);
        al1.add(145);
        al1.add(255);
        al1.add(195);

        /// now see if we do modification in between traversing it will not throw any exception
        /// Assuming al1 is a CopyOnWriteArrayList, this works because the iterator is
        /// reading a snapshot (copy) of the list.

        Iterator it = al1.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
            al1.add(44);
        }
        System.out.println("******************************");

        /// doesn't throw exception because the it object got a copy of the array list , and the modification
        /// happens in the original one not in the copy
        /// but see if we again traverse the arraylist it has 44 at the last


        /// If you want to see 44
        /// You need to create a new iterator:

        /// it = al1.iterator();
        ///
        /// while (it.hasNext()) {
        ///     System.out.println(it.next());
        /// }
        ///
        /// Now the new iterator takes a new snapshot of the updated list:
        /// [10,20,30,44]

        Iterator itr = al1.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println("******************************");

        /// similarly we have the list iterator as well using this we can give the index where to traverse from
        ///  so  we can also traverse inverse using this iterator

        ListIterator litr = al1.listIterator(al1.size());
        while (litr.hasPrevious()){
            System.out.println(litr.previous());
        }

    }
}
