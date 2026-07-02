class Generics <T>{

    private T variable_name;

    public Generics(T variable_name){
        this.variable_name = variable_name;
    }

    public void disp(){
        System.out.println("The type of t is :" + variable_name.getClass().getName());
    }

    public T getRef(){
        return variable_name;
    }
}

public class COLLECTION4_4 {

    public static void main(String[] args) {

        Generics<Integer> g = new Generics<>(44);
        g.disp();
        System.out.println(g.getRef());

        /// we can only write any data type in the collection because internally

        ///First, look at ArrayList
        /// Java has already written this class internally (simplified):
        ///
        /// class ArrayList<T> {
        ///     // ...
        /// }
        /// That's why you can write:
        ///
        /// ArrayList<Integer> list1 = new ArrayList<>();
        /// ArrayList<String> list2 = new ArrayList<>();
        ///
        /// Java already did the hard work for you.
    }
}
