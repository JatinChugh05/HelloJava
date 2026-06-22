import java.util.Scanner;


public class ARRAYS2_3 {

    public static void main(String[] args) {

        /// 2-D Jagged Array, mean here we don't have any fixed students

        int [][] marks = new int[3][0];

        /// it's like creating a memory location for 4 students in the 0th class
        marks[0] = new int[4];
        /// similarly
        marks[1] = new int[2];
        marks[2] = new int[3];


        Scanner sc = new Scanner(System.in);
        for(int i=0;i< marks.length;i++){

            for(int j=0;j<marks[i].length;j++){
                System.out.println("kindly enter marks of class:"+i+" student:"+  j);
                marks[i][j] = sc.nextInt();
            }
        }

        System.out.println("marks stored in an array are:");
        for(int i=0;i< marks.length;i++){
            for(int j=0;j<marks[i].length;j++){
                System.out.print(marks[i][j] +" " );
            }
            System.out.println();
        }

        /// arrays ---

        /// ==> arrays in java are treated as a object and hence memory will be allocated on heap
        /// ==> arrays are guarded with boundaries in java we can't access or allocate beyond them
        /// ==> arrays are homogenous storage locations
        /// ==> if we change the array size from 3 to say 4 then the previous array will not extend
        ///     and a new array will be created of size 4.
        /// ==> means we have fixed size arrays in java they don't grow or shrink
    }
}
