class A{

    private  String courseName;
    private int cost;
    private  String city;

    // setters and getters
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // constructor

    public A(String courseName, int cost, String city) {
        this.courseName = courseName;
        this.cost = cost;
        this.city = city;
    }

    /// ==> So there is a toString() method which is already present in the Object Class if we don't override that
    ///     then it will be used as it is and will print the address of the reference object,but if we override it
    ///     then we can also use it to check whether object is handling the data properly and working fine
    ///     so without even using the setters and getters we can get the value present in the object

    @Override
    public String toString() {
        return "A{" +
                "courseName='" + courseName + '\'' +
                ", cost=" + cost +
                ", city='" + city + '\'' +
                '}';
    }
}


public class ARRAYS3_3 {

    public static void main(String[] args) {

        A obj = new A("SpringBoot",13000,"Fazilka");
        System.out.println(obj);
    }
}
