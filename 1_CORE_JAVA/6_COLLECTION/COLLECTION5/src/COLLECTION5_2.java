import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/// Now suppose if we want to sort the objects then we can use the Interfaces Comparator
/// and Comparable which both comes under the Utility Collections Class


class Cricketer{

    int age;
    String name;
    Double avg;

    public Cricketer(int age, String name, Double avg) {
        this.age = age;
        this.name = name;
        this.avg = avg;
    }

    @Override
    public String toString() {
        return "Cricketer{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", avg=" + avg +
                '}';
    }
}

/// Now by three ways we can implement an Interface and can tell the compiler how to sort
/// 1.By implements key word

class Alpha implements Comparator<Cricketer>{

    @Override
    /// here this compare method is used and take two objects compare and then sort them internally
    public int compare(Cricketer o1, Cricketer o2) {

        if(o1.avg > o2.avg){
            return 1 ; /// means if greater than swap
        }
        else return -1; /// means don't swap if smaller
    }
}

public class COLLECTION5_2 {

    public static void main(String[] args) {


        Cricketer c1 = new Cricketer(35,"Virat",88.8);
        Cricketer c2 = new Cricketer(36,"Rohit",68.8);
        Cricketer c3 = new Cricketer(39,"Dhoni",78.8);

        ArrayList<Cricketer> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);
        list.add(c3);
        System.out.println(list);
//        Collections.sort(list);/// ce because compiler doesn't know which parameter to take for sorting
        System.out.println("********************");

        /// now we can use the Above written Alpha class to sort the objects,because it contains
        /// the information,on the basis of which parameter we are going to sort


        /// 1st way
//        Alpha a = new Alpha();
//        Collections.sort(list,a);
//        System.out.println(list);

        /// 2nd way -> anonymous inner classes

        Comparator <Cricketer> c = new Comparator<Cricketer>() {
            @Override
            public int compare(Cricketer o1, Cricketer o2) {

                if(o1.avg > o2.avg){
                return 1 ; /// means if greater than swap
                }
                else return -1; /// means don't swap if smaller
            }
        };

//        Collections.sort(list,c);
//        System.out.println(list);

        /// 3rd way --> if there's a one Abstract Method only then we can use the Lambda Expressions

        Comparator <Cricketer> lambda = (Cricketer o1, Cricketer o2) -> {

                if(o1.avg > o2.avg){
                    return 1 ; /// means if greater than swap
                }
                else return -1; /// means don't swap if smaller
        };
        Collections.sort(list,lambda);
        System.out.println(list);
    }
}
