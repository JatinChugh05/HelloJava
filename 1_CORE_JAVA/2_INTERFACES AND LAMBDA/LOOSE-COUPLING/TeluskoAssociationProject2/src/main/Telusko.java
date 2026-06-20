package main;

import Services.iCourses;

public class Telusko {

    private iCourses course;

    // used for the constructor injection

    public Telusko(iCourses course) {
        this.course = course;
    }

    // will be using for the setter injection
    public void setCourse(iCourses course) {
        this.course = course;
    }

    public Boolean GetCourse(Double amount){

        return course.getTheCourse(amount);
    }


}
