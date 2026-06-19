/// for this LaunchAmazon class the Target class is Amazon class because inside amazon class,we are making
/// use of services available in the different services classes

/// the services that amazon is using that are FedEx,BlueDart,FirstFlight they are called the dependent objects in
/// perspective of the amazon class

/// Amazon amz = new Amazon(new FedEx());
/// here the dependent object is FedEx currently
/// injecting the dependent object to the target class is called dependency injection
/// injecting the dependent object in the Target class through the help of constructor is called as constructor injection
/// similarly if we do that with the setter service then it is called setter injectiion

/// target class / object ==> a class where services of other classes are being used
/// dependent object / class ==> a class whose services will be used in the taget class




package main;

import services.FedEx;

public class LaunchAmazon {

    public static void main(String[] args) {

        /// constructor injection
        Amazon amz = new Amazon(new FedEx());

        // either we can give direct address of the required service or we can also directly pass it

        /// setter injection
//        FedEx  fed = new FedEx();
//        amz.setService(fed);
        /// now if  we created two injections at a time one is setter and the other is constructor the compiler will
        /// automatically execute the setter injection object
       amz.setService(new FedEx());

       Boolean status = amz.DelieverTheProduct(4545.0);
       if(status){
           System.out.println("produt is delievered successfully");
       }
       else{
           System.out.println("product is failed to delievered");
       }
    }
}
