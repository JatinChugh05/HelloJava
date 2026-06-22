import java.util.Scanner;

public class ARRAYS2_2 {

    public static void main(String[] args) {

        /// 2-D Regular Array ,like having fixed students for every class in below example

        int [][] marks = new int[3][4]; // means in 3 classes we have 4 students each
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
    }
}
