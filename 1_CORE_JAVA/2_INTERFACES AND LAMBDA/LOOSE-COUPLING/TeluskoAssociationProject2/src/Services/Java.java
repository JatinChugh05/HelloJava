package Services;

public class Java implements iCourses{

    @Override
    public Boolean getTheCourse(Double amount) {

        System.out.println("Java course is purchased and the price paid is:"+amount);
        return true;
    }
}
