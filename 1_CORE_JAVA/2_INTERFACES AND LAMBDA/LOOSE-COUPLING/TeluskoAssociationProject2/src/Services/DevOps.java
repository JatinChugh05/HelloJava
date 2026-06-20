package Services;

public class DevOps implements iCourses{

    @Override
    public Boolean getTheCourse(Double amount) {
        System.out.println("DevOps course is purchased and the price paid is:"+amount);
        return true;
    }
}
