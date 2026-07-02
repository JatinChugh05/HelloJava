import java.util.ArrayList;

class Employee{

    private Integer id;
    private String name;
    private String city;

    public Employee(String city, String name, Integer id) {
        this.city = city;
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}


public class COLLECTION4_3 {

    public static void main(String[] args) {

        ArrayList<Employee> Emp = new ArrayList<>();
        Emp.add(new Employee("Bengaluru","Roopna",1));
        Emp.add(new Employee("Mumbai","Rohit",2));
        Emp.add(new Employee("Pune","Rohan",3));

        for(Employee e :Emp){
            System.out.println(e);
        }
    }

    /// ok now if we talk about some cases

//    ArrayList<int> al = new ArrayList<int>(); /// primitive data types are not allowed
//    ArrayList<Object> al = new ArrayList<>(Integer);/// parent type of reference for child type of collection not allowed


}
