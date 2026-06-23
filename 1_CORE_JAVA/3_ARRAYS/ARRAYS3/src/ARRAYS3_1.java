class Alien{

    int id;
    String name;
    String course;
}

public class ARRAYS3_1 {

    public static void main(String[] args) {

        // creating array with objects

        Alien [] arr = new Alien[3]; // means we are creating 3 objects of alien type and their address will be
        // stored in the respective indexes

        arr[0] = new Alien();
        arr[1] = new Alien();
        arr[2] = new Alien();

        // or we can also create like that in the loop

//        for (int i=0;i< arr.length;i++){
//            arr[i] = new Alien();
//        }

        // initializing
        arr[0].id = 17;
        arr[0].name = "Jatin Chugh";
        arr[0].course = "Java SpringBoot";

        System.out.println(arr[0].id);
        System.out.println(arr[0].name);
        System.out.println(arr[0].course);
        /// see here the arr itself only carries the address of the 0th object at the 0th index
        System.out.println(arr[0]);

        /// we can also declare the arr elements like that
//        int array[] = {1,2,2,3};
        /// or
        int array [] = new int[] {1,2,2,20};
    }
}
