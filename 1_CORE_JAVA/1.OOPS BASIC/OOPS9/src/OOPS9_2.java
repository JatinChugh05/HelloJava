class Telusko{


    String name = "Telusko Edu";

    void disp(){
        System.out.println("Name is:"+name);
    }
}

class Alien extends Telusko{
    // see behind the scene there is a var **name** present,which is inherited from parent class can be only
    // accessible in the child class if it is not private if its private then there will be error
    /// Private members of the class will not get inherited and it ensures the encapsulation

    void disp2(){
//        name = "Jatin";
//        System.out.println("Name is:"+name);
    }
}



public class OOPS9_2 {

    static void main(String[] args) {

        Alien a = new Alien();
        a.disp2();

    }
}
