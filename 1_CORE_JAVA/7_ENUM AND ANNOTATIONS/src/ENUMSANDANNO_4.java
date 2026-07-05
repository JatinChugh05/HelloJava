/// ----------------------- Custom Annotations ---------------------- ///


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// here we are creating our own annotation
/// @ -> specifies the compiler that annotation type is being created
/// While creating the annotations we have to specify 2 things
/// 1--> Target of Annotation
///  annotations which are used to create the annotation are called meta annotations


@Target(ElementType.TYPE) /// means now this annotation can be only used with class or interfaces only
@Retention(RetentionPolicy.RUNTIME) /// means we can select until the time we want our annotation to work
/// see here we can also have the multivalued annotations


@ interface CricketPlayer1{

    /// attributes of annotation
    String country() default "India"; /// if i write default here with that value then we don't have to define that
    int age();
}


@CricketPlayer1(age = 35)  ///here compiler can automatically get the country as India if we don't write any
class ViratKohli1{

    private int innigs;

    public ViratKohli1(){

    }

    //    @CricketPlayer///  this is the error we are getting because of target type '@CricketPlayer' not applicable to method
    public int getInnigs() {
        return innigs;
    }

    public void setInnigs(int innigs) {
        this.innigs = innigs;
    }
}


public class ENUMSANDANNO_4 {

    public static void main(String[] args) {

        ViratKohli1 vk1 = new ViratKohli1();
        vk1.setInnigs(244);
        System.out.println(vk1.getInnigs());
    }
}

