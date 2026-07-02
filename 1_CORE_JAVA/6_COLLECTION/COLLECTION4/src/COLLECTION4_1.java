import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class COLLECTION4_1 {

    public static void main(String[] args) {

        /// So there is also a vector class which comes under the List and Enumeration interface

        Vector v = new Vector();
        v.add(100);
        v.add(200); /// this add method is from the List Interface
        v.addElement(300); /// this add method is from the Enumeration Interface
        v.addElement(400);

        System.out.println(v);

        /// we can also iterate

        Enumeration en = v.elements();
        while (en.hasMoreElements()){
            System.out.println(en.nextElement());
        }

        System.out.println("*****************************");

        /// we can also do it like that Because vector also belongs to list class and collections

        Iterator itr = v.iterator();
        while (itr.hasNext()){
            System.out.println(itr.next());
        }

        /// Type-safety => means that in case of the array or strings we are always sure about the type of the
        /// data present in the indexes of the array or the string

        int arr[] = new int[2];
        arr[0] = 2;
        /// so here we are sure about the type of data due to the earlier declaration


        /// But now if we talk about the ArrayList here we just know that this is a Object but we don't know
        /// whether it is of int,string,boolean or what type

        ArrayList al1 = new ArrayList();
        al1.add(100);
        al1.add(200);
        al1.add("Jatin");

        Integer data1 = (Integer) al1.get(0);
        System.out.println(data1);

        Integer data2 = (Integer) al1.get(1);
        System.out.println(data2);

//        Integer data3 = (Integer) al1.get(2);
//        System.out.println(data3); /// here it will throw exception because we think it of int type but in actual it's of Str type

    }
}
