package Services;

public class SpringBoot implements iCourses {

    @Override
    public Boolean getTheCourse(Double amount) {
        System.out.println("SpringBoot course is purchased and the price paid is:"+amount);
        return true;
    }
}
