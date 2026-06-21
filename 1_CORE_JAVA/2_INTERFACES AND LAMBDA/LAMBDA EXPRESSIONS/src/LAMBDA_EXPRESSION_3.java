interface P{
    void Show();
}

/// normal interface - multiple methods
/// Functional interface - single method
/// marked interface - no methods
/// we can also use the annotation of functional interface to restrict the entry of methods without body or imple. > 1


@FunctionalInterface
interface Q{
    void getData();
//    void hlo();

    /// but still we can write the methods with body using default keyword

   default void disp(){
        System.out.println("hlo everyone");
   }

   ///  we can also implement the methods which are already defined in the object class

    String toString();

}

public class LAMBDA_EXPRESSION_3 {

    public static void main(String[] args) {

        P obj = new P(){

            @Override
            public void Show() {
                System.out.println("in Show");
            }
        };obj.Show();


        /// lambda expression works with one method only
        Q obj1 = () -> System.out.println("Show Data");
        obj1.getData();
    }
}
