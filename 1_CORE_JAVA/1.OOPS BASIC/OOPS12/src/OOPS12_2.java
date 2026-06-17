class AeroPlane1{

    public void takingOff(){
        System.out.println("Aeroplane1 must takeoff");
    }

    public void fly(){
        System.out.println("Aeroplane1 is flying");
    }

    public void landing(){
        System.out.println("Aeroplane1 is landing");
    }
}

class CargoPlane1 extends AeroPlane1{

    public void takingOff(){
        System.out.println("Cargoplane1 must takeoff");
    }

    public void fly(){
        System.out.println("Cargoplane1 is flying");
    }

    public void landing(){
        System.out.println("Cargoplane1 is landing");
    }
}

class FighterPlane1 extends AeroPlane1{

    public void takingOff(){
        System.out.println("Fighter-plane1 must takeoff");
    }

    public void fly(){
        System.out.println("Fighter-plane1 is flying");
    }

    public void landing(){
        System.out.println("Fighter-plane1 is landing");
    }
}

class PassengerPlane1 extends AeroPlane1{

    public void takingOff(){
        System.out.println("PassengerPlane1 must takeoff");
    }

    public void fly(){
        System.out.println("PassengerPlane1 is flying");
    }

    public void landing(){
        System.out.println("PassengerPlane1 is landing");
    }
}

class Airport{

    public void permit(AeroPlane1 aeroplane){
        aeroplane.takingOff();
        aeroplane.fly();
        aeroplane.landing();
    }
}



public class OOPS12_2 {

    static void main(String[] args) {

        CargoPlane1 cp = new CargoPlane1();

        FighterPlane1 fp = new FighterPlane1();

        PassengerPlane1 pp = new PassengerPlane1();

        // previously we are calling every method for every child class separately using
        // parent type of reference variable

        /// instead we can do that
        /// this shows the 1:M that is runtime polymorphism
        Airport a = new Airport();

        a.permit(cp);
        System.out.println("****************");
        a.permit(fp);
        System.out.println("****************");
        a.permit(pp);
    }

    /// when there is a runtime polymorphism,then

    /// 1. the objects of the child classes should have parent type reference
    /// 2. and also there should be method overriding

}

