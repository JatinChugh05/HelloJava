import java.util.ArrayList;
import java.util.List;

class Human{

    int age;

    public void disp(){
        System.out.println("Humans are the best creatures");
    }
}

class Student extends Human{

}

class Employee1{

}



public class COLLECTION4_5 {

    static void main(String[] args) {

        Object obj = new Object();
        String str = new String("Jatin Chugh");

        obj = str;
//        str = obj; /// compilation error comes then we have downcast

        /// similarly

        Human h = new Human();
        Student s = new Student();

        h = s;
//        s = h;/// ce or downcast

        /// now if we create two arraylist with different object types

        ArrayList<Human> hlist1 = new ArrayList<>();
        ArrayList<Student> slist1 = new ArrayList<>();

//        hlist1 = slist1; /// gives error because Required type: ArrayList <Human> .Provided: ArrayList <Student>



        ArrayList<?> hlist2 = new ArrayList<>(); /// ? => unknown type or WildCards
        ArrayList<Student> slist2 = new ArrayList<>();
        /// now if we give the reference
        hlist2 = slist2;

        /// now if we talk about -> Upper Bound


        ArrayList<? extends Human> hlist3 = new ArrayList<>(); /// ? => means reference variable can either refer to a human or child of human
        ArrayList<Student> slist3 = new ArrayList<>();
        ArrayList<Employee1> elist3 = new ArrayList<>();
        ArrayList<Object> olist3 = new ArrayList<>();
        ArrayList<Human> humanlist3 = new ArrayList<>();
        /// now if we give the reference
        hlist3 = slist3;
//        hlist3 = elist3;  // ce , because there is no relation bw human and employee1
//        hlist3 = olist3;  // ce , because here it is referring to parent not the Human or child of human
        hlist3 = humanlist3; // no ce because here it is referring to Human itself


        /// Now if we talk about -> Lower Bound

        ArrayList<? super Human> hlist4 = new ArrayList<>(); /// ? => means reference variable can either refer to a human or parent of human
        ArrayList<Student> slist4 = new ArrayList<>();
        ArrayList<Employee1> elist4 = new ArrayList<>();
        ArrayList<Object> olist4 = new ArrayList<>();
        ArrayList<Human> humanlist4 = new ArrayList<>();

//        hlist4 = slist4;/// ce,because we are referring to child,but we can either refer to human or its parent
        hlist4 = humanlist4;
        hlist4 = olist4;
//        hlist4 = elist4 /// ce, because there isn't even any relation bw them


        /// now we will see the real use :

        ArrayList<Human> hl = new ArrayList<>();
        hl.add(new Human());
        hl.add(new Human());
        hl.add(new Human());
        invoke(hl); /// no error because it accepts either human or child of human


        ArrayList<Student> sl = new ArrayList<>();
        sl.add(new Student());
        sl.add(new Student());
        sl.add(new Student());
        invoke(sl); /// no error because it accepts either human or child of human
    }

    public static void invoke(List < ? extends Human> list){

        for(Human h:list){
            System.out.println(h);
        }
    }

}

/// YES! Now let's relate it to your exact code, because this is where the confusion comes from.
///
/// Object obj = new Object();
/// String str = new String("Jatin Chugh");
///
/// obj = str;
/// str = obj;    // ❌ Error
///
/// Let's draw what happens.
///
/// Step 1
/// Object obj = new Object();
///
/// Memory:
///
/// obj ---------> Object
/// Step 2
/// String str = new String("Jatin Chugh");
///
/// Memory:
///
/// obj ---------> Object
///
/// str ---------> String ("Jatin Chugh")
///
/// So far, there are 2 objects.
///
/// Step 3
/// obj = str;
///
/// This does NOT copy the String.
///
/// It only changes where obj points.
///
/// Now:
///
/// obj ---------+
///              |
///              v
///         String ("Jatin Chugh")
///              ^
///              |
/// str ---------+
///
/// The original Object object now has no references and will be garbage collected.
///
/// Step 4
///
/// Now you write
///
/// str = obj;
///
/// You are thinking:
///
/// "But obj is pointing to a String, so why doesn't it work?"
///
/// Here's the reason.
///
/// Java doesn't see this:
/// obj ---> String object
///
/// It sees the declaration:
///
/// Object obj;
///
/// Java thinks:
///
/// "obj is an Object reference."
///
/// And an Object reference can point to anything.

/// for more clarity can refer to that pdf : /media/jatin/data/downloads/Why Can't ArrayList-Student- Refer to ArrayList-Human-.pdf