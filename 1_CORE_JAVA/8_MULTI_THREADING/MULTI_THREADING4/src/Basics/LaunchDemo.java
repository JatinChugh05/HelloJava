package Basics;

public class LaunchDemo {

    public static void main(String[] args) {

        System.out.println("Telusko learning app");

        int a = 1;
        int b = 20;

        for(int i=0;i<3;i++) {
            System.out.println("Focus is the key to master any skill");
        }

        disp(); /// now if through this break point if we want to go to the function , we have to use step into

        System.out.println("Telusko learning app logged out");
    }

    public static void disp(){
        System.out.println("disp method");
    }
}
