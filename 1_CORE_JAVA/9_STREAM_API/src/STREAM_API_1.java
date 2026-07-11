import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class STREAM_API_1 {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(5);
        list.add(12);
        list.add(18);
        list.add(72);
        list.add(44);

        /// as the for each method in the stream interfaces requires a consumer interface as a parameter to execute

        /// so here we are implementing the consumer interface using the anonymous object approach
        Consumer<Integer> consumer = new Consumer<>(){

            @Override
            public void accept(Integer n) {
                System.out.println(n);
            }
        };

        list.forEach(consumer);
        System.out.println("*********************");

        /// we can also implement the Consumer interface using the  lambda expressions
        Consumer<Integer> consumer1 =(n) ->System.out.println(n);
        list.forEach(consumer1);
        System.out.println("*********************");

        /// instead we directly write the lambda expression like that -:

        list.forEach((n) -> System.out.println(n));
    }
}

