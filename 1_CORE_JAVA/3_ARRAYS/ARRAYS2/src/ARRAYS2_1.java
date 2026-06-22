import java.util.Scanner;

public class ARRAYS2_1 {

    public static void main(String[] args) {

        /// array declaration and user input

        int [] marks = new int[5];
        int n = marks.length;

        Scanner sc = new Scanner(System.in);

        /// taking user input
        for(int i=0;i<n;i++){
            System.out.println("Kindly enter the marks of Student "+i);
            marks[i] = sc.nextInt();
        }

        System.out.println("marks of student stored in arr:");

        for(int i=0;i<n;i++){
            System.out.println(marks[i] + " ");
        }
    }
}
