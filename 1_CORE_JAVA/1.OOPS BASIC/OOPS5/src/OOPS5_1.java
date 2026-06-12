class learner{

    // here we will se the use of *this* keyword

    public int id;
    private String name;
    private String city;

    // now using setter

    void setId(int id) {
      //id = id; // that same name of local and instance variable will give the shadowing
        // problem means the jvm will confuse bw the given value of the local variable
        // and the automatically assigned value of instance variable and hence prints
        // for int - 0, string - null


        // -------------------this--------------------------//
        // to avoid this problem we have to use either the different names or we can use this keyword

        // this keyword carries the address of the currently running object in the system and hence
        // allocates value of currently runn ing object data and also helps to differentiate bw them.

//        this.id = id;
    }

    void setName(String name){
        this.name = name;
    }

    void setCity(String city){
        this.city = city;
    }


    // now using getters

    int getId(){
        return id;
    }

    String getName(){
        return name;
    }

    String getCity(){
        return city;
    }
}


public class OOPS5_1 {

    public static void main(String[] args) {

        learner l = new learner();
        l.setId(17);
        l.setName("Jatin Chugh");
        l.setCity("Fazilka");

        System.out.println(l.getId());
        System.out.println(l.getName());
        System.out.println(l.getCity());
    }
}
