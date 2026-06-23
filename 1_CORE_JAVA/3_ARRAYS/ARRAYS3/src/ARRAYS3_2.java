import java.util.Arrays;

class Telusko{

    int id;
    String name;
    String course;
}
public class ARRAYS3_2 {

    public static void main(String[] args) {

        Telusko t = new Telusko();
        System.out.println(t);
        System.out.println(t.getClass().getName());
        /// see here we can create the object of telusko type only because there exists a class Telusko

        /// similarly there is a Array class behind the scene when we create a arr object

        // now see if we create arr

        int a[] = new int[4];
        System.out.println(a);
        System.out.println(a.getClass().getName());

        // similarly the output changes for the 2d arr
        int ar[][] = new int[4][2];
        System.out.println(ar);
        System.out.println(ar .getClass().getName());

        /// unlike in string we don't have any predefined functions to manipulate the data of arrays,
        /// but we do have a utility class for the support which contains some predefined functions in it


        int array[] = {1,2,5,3,0};
        Arrays.sort(array);
        System.out.println("sorted arr is:");

        /// simple for loop
        for (int i=0;i< array.length;i++){
            System.out.println(array[i]);
        }

        ///we can alsp do the same thing by using  for each loop
        System.out.println("sorted arr is:");
        for (int b: array){
            System.out.println(b);
        }
        System.out.println("********************");


        /// for multiple dimension we can also write the for each loop

        int hlo[][] = {{1,1,2},{4,5,8}};

        for( int row[]: hlo){

            for(int el : row){
                System.out.print(el + " ");
            }
            System.out.println();
        }
    }
}
