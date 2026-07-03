import java.util.ArrayList;
import java.util.Collections;

class Cricketer1 implements Comparable<Cricketer1>{

    int age;
    String name;
    Double avg;

    public Cricketer1(int age, String name, Double avg) {
        this.age = age;
        this.name = name;
        this.avg = avg;
    }

    @Override
    public String toString() {
        return "Cricketer1{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", avg=" + avg +
                '}';
    }

    @Override
    public int compareTo(Cricketer1 o) {
        if(this.avg > o.avg){
            return 1;
        }
        else return -1;
    }
}


public class COLLECTION5_3 {

    public static void main(String[] args) {

        Cricketer1 c1 = new Cricketer1(35,"Virat",88.8);
        Cricketer1 c2 = new Cricketer1(36,"Rohit",68.8);
        Cricketer1 c3 = new Cricketer1(39,"Dhoni",78.8);

        ArrayList<Cricketer1> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);
        list.add(c3);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
    }
}


/// Comparable Interface                                    Comparator Interface
/// Implemented inside the class	                      Implemented outside the class
/// Method: compareTo()           	                      Method: compare()
/// Used when there is one natural way of sorting	      Used when there can be multiple ways of sorting
/// Collections.sort(list)	                              Collections.sort(list, comparator)

/// CompareTo Working ==>

/// # WORKING OF compareTo() IN COMPARABLE
///
/// When we write
///
/// ```java
/// Collections.sort(list);
/// ```
///
/// we **do not** call `compareTo()` ourselves.
///
/// Instead, `Collections.sort()` internally starts comparing the objects present in the list.
///
/// Suppose the list contains:
///
/// ```text
/// Virat (88.8)
/// Rohit (68.8)
/// Dhoni (78.8)
/// ```
///
/// Internally, Java compares two objects at a time (using its sorting algorithm) by calling:
///
/// ```java
/// Virat.compareTo(Rohit);
/// Virat.compareTo(Dhoni);
/// Dhoni.compareTo(Rohit);
/// ...
/// ```
///
/// Whenever Java calls
///
/// ```java
/// this.compareTo(o);
/// ```
///
/// * `this` → Current object (the object on which `compareTo()` is called)
/// * `o` → The object passed by Java for comparison
///
/// Example:
///
/// ```java
/// Virat.compareTo(Rohit);
/// ```
///
/// Here,
///
/// ```text
/// this = Virat
/// o    = Rohit
/// ```
///
/// Now `compareTo()` compares both objects and returns:
///
/// ```text
/// Positive Number  (>0)  → Current object (this) should come AFTER the other object.
///
/// Negative Number  (<0)  → Current object (this) should come BEFORE the other object.
///
/// Zero             (0)   → Both objects are considered equal.
/// ```
///
/// Example:
///
/// ```java
/// @Override
/// public int compareTo(Cricketer o) {
///
///     if (this.avg > o.avg)
///         return 1;
///
///     else if (this.avg < o.avg)
///         return -1;
///
///     else
///         return 0;
/// }
/// ```
///
/// Suppose Java calls:
///
/// ```java
/// Virat.compareTo(Rohit);
/// ```
///
/// Values:
///
/// ```text
/// this.avg = 88.8
/// o.avg    = 68.8
/// ```
///
/// Since `88.8 > 68.8`, the method returns `1`.
///
/// Java understands that **Virat should come after Rohit** and rearranges the objects accordingly.
///
/// This process continues until all the objects in the list are sorted.
///
/// **Important Points:**
///
/// * We never call `compareTo()` manually while sorting.
/// * `Collections.sort()` automatically calls `compareTo()` whenever two objects need to be compared.
/// * `compareTo()` always compares **two objects at a time**.
/// * The returned value tells Java how to arrange those two objects.