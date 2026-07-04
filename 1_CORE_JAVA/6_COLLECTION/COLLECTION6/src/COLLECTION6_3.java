import java.util.*;

/// -------------------- Application -----------///


class Passport{

    private String name;
    private String city;
    private String country;

    public Passport(String name, String city, String country) {
        this.name = name;
        this.city = city;
        this.country = country;
    }

    @Override
    public String toString() {
        return "Passport{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}

public class COLLECTION6_3 {

    public static void main(String[] args) {

        Passport pass1 = new Passport("Rohan","Bengaluru","India");
        Passport pass2 = new Passport("Rohit","Mumbai","India");
        Passport pass3 = new Passport("Rahul","Clagary","Canada");

        Integer id1 = 101;
        Integer id2 = 201;
        Integer id3 = 301;

        HashMap<Integer,Passport> hm = new HashMap<>();
        hm.put(id1,pass1);
        hm.put(id2,pass2);
        hm.put(id3,pass3);
//        System.out.println(hm);

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter your passport no:");

        Integer userNo = sc.nextInt();

        Set<Map.Entry<Integer,Passport>> entry = hm.entrySet();
        Boolean flag = false;
        Iterator<Map.Entry<Integer, Passport>> itr = entry.iterator();

        while (itr.hasNext()){

            Map.Entry<Integer,Passport> Keyvalue = itr.next();
            Integer key = Keyvalue.getKey();
            System.out.println(key);

            if(key.equals(userNo)){
                System.out.println("Plz find your passport details below:");
                System.out.println(Keyvalue.getValue());
                flag = true;
            }
        }

        if(flag == false){
            System.out.println("Unable to fetch your information");
        }
    }
}


/// Quick Summary
/// Code	Objects Created	==	equals()
/// Integer a = 100; Integer b = 100;	One cached object	✅ true	✅ true
/// Integer a = 201; Integer b = 201;	Two separate objects	❌ false	✅ true
/// Integer a = new Integer(100); Integer b = new Integer(100);	Two separate objects	❌ false	✅ true
/// Interview Tip
///
/// If an interviewer asks:
///
/// "Why is Integer a = 100; Integer b = 100; a == b true, but the same code with 200 is false?"
///
/// The answer is:
///
/// Because Integer.valueOf() caches Integer objects in the range -128 to 127. Values inside this range
/// reuse the same cached object, while values outside the range create new objects.