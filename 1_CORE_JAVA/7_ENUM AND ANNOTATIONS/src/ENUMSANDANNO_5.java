/// ----------------------- Custom Annotations ---------------------- ///


import java.lang.annotation.*;


@Target({ElementType.TYPE,ElementType.METHOD,ElementType.LOCAL_VARIABLE,ElementType.CONSTRUCTOR,ElementType.FIELD}) /// means now this annotation can be only used with class or interfaces only
@Retention(RetentionPolicy.RUNTIME) /// means we can select until the time we want our annotation to work
/// see here we can also have the multivalued annotations


@ interface CricketPlayer2{

    String country() default "India"; /// if i write default here with that value then i don't have to define that
    int age() default 35;
}


@CricketPlayer2(age = 35)  ///here compiler can automatically get the country as India if we don't write any
class ViratKohli2{

    private int innigs;

    public ViratKohli2(){

    }

    //    @CricketPlayer///  this is the error we are getting because of target type '@CricketPlayer' not applicable to method
    public int getInnigs() {
        return innigs;
    }

    public void setInnigs(int innigs) {
        this.innigs = innigs;
    }
}


public class ENUMSANDANNO_5 {

    public static void main(String[] args) {

        ViratKohli2 vk2 = new ViratKohli2();
        vk2.setInnigs(244);
        System.out.println(vk2.getInnigs());
        System.out.println("**************************");

        /// now if we want to get the information about the data of the annotation used in the class

        Class<? extends ViratKohli2> c = vk2.getClass(); /// here the data of that vk2 object of type viratkohli2 get returned
         Annotation an = c.getAnnotation(CricketPlayer2.class); /// through this we can get the info of this annotation
         CricketPlayer2 cr = (CricketPlayer2) an; /// in the above line we can directly even write the annotation
        /// of the CricketPlayer2 type but we write the Annotation parent class hence we have to do down-casting here

         int age = cr.age();
         String country = cr.country();
         System.out.println(age);
         System.out.println(country);


    }
}

/// First, understand the life cycle of a Java program
/// When you write Java code, it goes through three stages:

/// You write code
///       │
///       ▼
/// .java file
///       │
///       │  (Compiler javac)
///       ▼
/// .class file (Bytecode)
///       │
///       │  (JVM)
///       ▼
/// Program Running

/// So there are three stages:
///
/// Source Code (.java)
/// Compiled Code (.class)
/// Runtime (JVM executing)
///
/// The question is:
/// How long should an annotation survive?
/// That's exactly what Retention Policy decides.


/// One-Line Memory Trick -->
/// | Retention Policy | Lives Until             | Reflection Can Read? | Common Use                                 |
/// | ---------------- | ----------------------- | -------------------- | ------------------------------------------ |
/// | `SOURCE`         | Compilation only        | ❌ No                 | Compiler checks like `@Override`           |
/// | `CLASS`          | Stored in `.class` file | ❌ No                 | Bytecode tools (default if none specified) |
/// | `RUNTIME`        | Program execution       | ✅ Yes                | Frameworks like Spring and Hibernate       |