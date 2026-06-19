package services;

public class FirstFlight implements iDelieveryService{

    public Boolean delieverProduct(Double amount){

        System.out.println("Product delieverd through FirstFlight and amount paid is:"+amount);
        return true;
    }
}
