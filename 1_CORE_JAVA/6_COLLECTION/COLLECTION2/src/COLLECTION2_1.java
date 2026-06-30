import java.util.*;

public class COLLECTION2_1 {

    public static void main(String[] args) {

        /// ------------------------ ArrayList ------------------------- ///

        ArrayList al1 = new ArrayList();
        al1.add(100);
        al1.add(200);
        al1.add(44.5);
        al1.add("Jatin");
        al1.add("Chugh");
//        System.out.println(al1);

        ArrayList al2 =new ArrayList();
        al2.add(10);
        al2.add(20);
        al2.add(0,44);
        al2.addAll(al1);
//        System.out.println(al2);
//        System.out.println(al2.contains(20));
//        System.out.println(al2.containsAll(al1));

        /// -------------------------- LinkedList ------------------------ ///

        LinkedList ll1 = new LinkedList();
        ll1.add(10);
        ll1.add("Java");
        ll1.add("Bengaluru");
        ll1.add(20);
//        System.out.println(ll1);

        ll1.addFirst(50);
        ll1.addLast(54);
        ll1.add(0,"Telusko");
//        System.out.println(ll1);

        ll1.offerFirst("Spring Boot");
//        System.out.println(ll1);

//        System.out.println(ll1.peek());
//        System.out.println(ll1);

        /// poll removes the peek element
//        System.out.println(ll1.poll());
//        System.out.println(ll1);


        /// ----------------------- Array Dequeue -------------------- ///

        /// But here we can't do indexed based insertion
        /// can also add elements from the front and back as well

        ArrayDeque ad = new ArrayDeque();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        ad.add(40);
//        System.out.println(ad);


        /// -------------------- Priority Que ------------------------- ///
        /// doesn't maintain the order of the insetion
        /// in min heap we add the data level wise and at every insertion we ensure that the parent should be smaller
        /// than the child element

        PriorityQueue pq = new PriorityQueue();
        pq.add(100);
        pq.add(50);
        pq.add(150);
        pq.add(25);
        pq.add(75);
        pq.add(125);
        pq.add(175);

//        System.out.println(pq);

        /// ------------------------- TreeSet----------------------///

        /// internally it uses the BST,it sorts the elements in the ascending order using Inorder Traversal
        /// in above collection types duplicates are allowed but here duplicates are not allowed
        TreeSet ts = new TreeSet();
        ts.add(100);
        ts.add(50);
        ts.add(150);
        ts.add(25);
        ts.add(75);
        ts.add(125);
        ts.add(175);
        System.out.println(ts);

        System.out.println(ts.ceiling(50));/// now it checks if 50 is there and if its there then it will return 50,
        /// else it will return the just higher value;
        System.out.println(ts.higher(50)); /// it doesn't check if 50 is there or not,it returns the just higher value

        System.out.println(ts.tailSet(75)); /// prints the value higher than 75 including 75;
        System.out.println(ts.headSet(75)); ///   prints the values lower than 75 excluding 75
    }
}
