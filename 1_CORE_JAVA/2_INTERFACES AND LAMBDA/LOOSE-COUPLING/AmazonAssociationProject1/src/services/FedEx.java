package services;

public class FedEx implements iDelieveryService{

    public Boolean delieverProduct(Double amount){

        System.out.println("Product delieverd through FedEx and amount paid is:"+amount);
        return true;
    }
}
