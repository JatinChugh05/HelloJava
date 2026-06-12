//A constructor is a special member function of a class that is automatically called when an object is created. Its main purpose is to initialize the object's
// data members.

//Characteristics of Constructors
//1.Name of constructor is the same as the class name.
//2.It has no return type (not even void).
//3.Called automatically when an object is created.

class Dog{

    private int cost;
    private String name;
    private String color;

    // now using constructor we will set the object values during its creation in the running time

    // parameterized constructor
    Dog(int cost,String name,String color){
        this.cost = cost;
        this.name = name;
        this.color = color;
    }

    // default constructor
    Dog(){
        System.out.println("default constructor is called");
        cost = 5;
        name = "bruno";
        color = "white";
    }
    // therefore creating constructors with same name and different parameters is called Constructor Overloading

    // setters //

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // getters //

    public int getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }
}




public class OOPS5_2 {

    public static void main(String[] args) {
        Dog d1 = new Dog(4,"sheru","black");

        System.out.println(d1.getCost());
        System.out.println(d1.getName());
        System.out.println(d1.getColor());
        System.out.println("***************************************");

        // see here we will get the error as we already defined the constructor so the java complier will not
        // call the default constructor

//        Dog d2 = new Dog();

        // now to avoid that error we can create our own default constructor

        Dog d3 = new Dog();
        System.out.println(d3.getCost());
        System.out.println(d3.getName());
        System.out.println(d3.getColor());
    }
}
