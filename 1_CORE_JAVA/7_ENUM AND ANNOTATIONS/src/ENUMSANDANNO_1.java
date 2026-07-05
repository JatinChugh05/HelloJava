/// Enums -> An enum is a special data type used to represent a fixed set of constants

/// Every Enum is actually a Class
/// Many beginners think enum is just a list.
/// Actually,
///
/// enum Laptop{
///     DELL,
///     HP,
///     ASUS
/// }
///
/// is internally similar to
///
/// final class Laptop{
///
///     public static final Laptop DELL = new Laptop();
///     public static final Laptop HP = new Laptop();
///     public static final Laptop ASUS = new Laptop();
/// }
/// That's why
/// Laptop l = Laptop.DELL;
/// works.

/// internally this class is created and implements an enum interface
///
enum Week{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

enum Result{

    PASS,FAIL,NR;

    /// internally it creates the instances of the above declared values or variables
    /// public static final Result PASS = new()Result;
    /// public static final Result FAIL = new()Result;
    /// public static final Result NR = new()Result;
    /// so according to that 3time the constructor gets  call internally when they are initialized


    int marks;

    Result(){
        System.out.println("Constructor of Enum");
    }

    public void setMarks(int marks){
        this.marks = marks;
    }

    public int getMarks(){
        return marks;
    }
}

public class ENUMSANDANNO_1 {

    public static void main(String[] args) {

        Week day = Week.THURSDAY;
        System.out.println(day);
        System.out.println("*********************");

        /// to get index
        int index = Week.THURSDAY.ordinal();
        System.out.println(index);
        System.out.println("*********************");


        Week [] arr = Week.values(); /// now we can iterate and can get the values
        for(Week w : arr){
            System.out.println(w);
        }
        System.out.println("*********************");

        /// similarly we can create the another enum and see we can  have methods,variables and constructors as well in them


        Result res =  Result.PASS;
        res.setMarks(44);
        System.out.println(res.getMarks());
        System.out.println("*********************");

        /// we can also declare it like that

        Result.PASS.setMarks(98);
        int marks1 =  Result.PASS.getMarks();
        System.out.println(marks1);
        System.out.println("*********************");

        int marks2 = Result.FAIL.getMarks();
        System.out.println(marks2);
    }
}
