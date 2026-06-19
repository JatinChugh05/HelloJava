package main;


import services.iDelieveryService;

public class Amazon {

    /// see here we create the reference of the iDelievryService interface
    /// and here we code to interface,means all the classes like FedEx,BlueDart,
    /// FirstFlight implements the common interface that is iDelievryService
    /// so now using the parent type of refernce for child type of object
    /// we can call any of the above classes.
    private iDelieveryService service;

    // through this setter we can set the required service

    public void setService(iDelieveryService service) {  // iDelieveryService service = new FedEx();
        this.service = service;
    }

    /// instead of creating a separate function for that we can also do that with a constructor as well

    public Amazon(iDelieveryService service){
        this.service = service;
    }


    /// now to use the service we can do that way but for that we have to import the service we use

    public Boolean DelieverTheProduct(Double amount){

        return service.delieverProduct(amount);
    }

}
