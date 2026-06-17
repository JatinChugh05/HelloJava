class AeroPlane{

    public void takingOff(){
        System.out.println("Aeroplane must takeoff");
    }

    public void fly(){
        System.out.println("Aeroplane is flying");
    }

    public void landing(){
        System.out.println("Aeroplane is landing");
    }
}

class CargoPlane extends AeroPlane{

    public void takingOff(){
        System.out.println("Cargoplane must takeoff");
    }

    public void fly(){
        System.out.println("Cargoplane is flying");
    }

    public void landing(){
        System.out.println("Cargoplane is landing");
    }
}

class FighterPlane extends AeroPlane{

    public void takingOff(){
        System.out.println("Fighter-plane must takeoff");
    }

    public void fly(){
        System.out.println("Fighter-plane is flying");
    }

    public void landing(){
        System.out.println("Fighter-plane is landing");
    }
}

class PassengerPlane extends AeroPlane{

    public void takingOff(){
        System.out.println("PassengerPlane must takeoff");
    }

    public void fly(){
        System.out.println("PassengerPlane is flying");
    }

    public void landing(){
        System.out.println("PassengerPlane is landing");
    }
}



public class OOPS12_1 {

    public static void main(String[] args) {

        CargoPlane cp = new CargoPlane();

        FighterPlane fp = new FighterPlane();

        PassengerPlane pp = new PassengerPlane();

        // creating reference var only not the object

        AeroPlane aeroPlane;

        /// now the aeroplane reference object will also point to the Cargoplane object

        aeroPlane = cp;

        aeroPlane.takingOff();
        aeroPlane.fly();
        aeroPlane.landing();
        System.out.println("******************");

        /// now, similarly the aeroplane reference object will also point to the FighterPlane object

        aeroPlane = fp;

        aeroPlane.takingOff();
        aeroPlane.fly();
        aeroPlane.landing();
        System.out.println("******************");

        /// now, similarly the aeroplane reference object will also point to the PassengerPlane object

        aeroPlane = pp;

        aeroPlane.takingOff();
        aeroPlane.fly();
        aeroPlane.landing();

        /// this shows the 1:M nature of the parent type reference object
    }
}
