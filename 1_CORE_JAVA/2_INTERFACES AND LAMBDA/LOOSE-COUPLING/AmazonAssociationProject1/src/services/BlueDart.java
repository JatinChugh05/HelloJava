package services;

public class BlueDart implements iDelieveryService{

    public Boolean delieverProduct(Double amount){

        System.out.println("Product delieverd through BlueDart and amount paid is:"+amount);
        return true;
    }
}
