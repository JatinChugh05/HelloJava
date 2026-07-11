import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class STREAM_API_2 {

    public static void main(String[] args) {


        List<Integer> list = new ArrayList<>();

        list.add(55);
        list.add(12);
        list.add(80);
        list.add(72);
        list.add(44);

//        System.out.println(list);
        /// if we want to sort, we can but the original list is completely changed
//        Collections.sort(list);
//        System.out.println(list);

        /// but if we want that the original list remain as it is,but still we want to process the data then we
        /// can create the stream of that collection

        Stream<Integer> streamData1 = list.stream(); /// it returns the new object referring to the arraylist object,and it doesn't
        /// copy or store the data it just has the reference,internally it just knows how to read from it

        Stream<Integer> sortedStream = streamData1.sorted();
        System.out.println("Original intact List:");
        System.out.println(list);
        System.out.println("**********************");

        /// list that got  sorted has same data , but we are not changing the original list
        System.out.println("Stream list:");
//        sortedStream.forEach(n -> System.out.println(n));
        System.out.println("**************");

        /// if any stream is consumed once can't be used again for any task , see in the above example streamData1 got
        /// used so we can't use that again to perform  any other task

//        Stream<Integer> StreamData2 =  sortedStream.map(n->n*2); /// so therefore this will through exception we can't do that

        /// map() → Change every item :
        /// But we can now use the SortedStream because we haven't used this for any changes ,right now it's just used for storing

       Stream<Integer> streamData2 = sortedStream.map(n->n*2);
       streamData2.forEach(n->System.out.println(n)); /// we are able to use because we commented the line no:37 as we can
        /// only use it once
    }
}

