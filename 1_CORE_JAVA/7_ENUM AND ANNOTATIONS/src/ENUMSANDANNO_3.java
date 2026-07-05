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
/// 2--> Retention Policy time period


@Target(ElementType.TYPE) /// means now this annotation can be only used with class or interfaces only
@Retention(RetentionPolicy.RUNTIME) /// means we can select until the time we want our annotation to work

@ interface CricketPlayer{


}


@CricketPlayer
class ViratKohli{

    private int innigs;

    public ViratKohli(){

    }

//    @CricketPlayer///  this is the error we are getting because of target type '@CricketPlayer' not applicable to method
    public int getInnigs() {
        return innigs;
    }

    public void setInnigs(int innigs) {
        this.innigs = innigs;
    }
}


public class ENUMSANDANNO_3 {

    public static void main(String[] args) {

        ViratKohli vk = new ViratKohli();
        vk.setInnigs(244);
        System.out.println(vk.getInnigs());
    }
}
