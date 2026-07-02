import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class COLLECTION4_6 {

    public static void main(String[] args) {

        List<Integer> ls = Arrays.asList(10,20,30,40);
    }
    ///List is an interface.
    /// Arrays is a utility class.
    /// asList() is a static method.
    /// It converts elements into a fixed-size List.
    /// set() is allowed.
    /// add() and remove() throw UnsupportedOperationException.
    /// To get a resizable list, wrap it with:

    /// we can also return any type of collection which comes under the iterable interfaces due to polymorphism

    public static Iterable<Integer> getclass(){
        return new ArrayList<Integer>(); /// due to polymorphism
    }
}
