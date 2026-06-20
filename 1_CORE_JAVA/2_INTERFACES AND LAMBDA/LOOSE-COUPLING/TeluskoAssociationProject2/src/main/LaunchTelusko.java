package main;

import Services.SpringBoot;

public class LaunchTelusko {

    public static void main(String[] args) {

        Telusko tl = new Telusko(new SpringBoot());
        Boolean status = tl.GetCourse(4566.0);
        if(status){
            System.out.println("course is purchased successfully ");
        }
        else{
            System.out.println("failed to purchase a course");
        }
    }
}
