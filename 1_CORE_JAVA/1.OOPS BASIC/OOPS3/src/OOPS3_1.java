class addition{

    int add(int n1,int n2){
        return n1+n2;
    }

    double add(int n1,int n2,double n3){
        return n1+n2+n3;
    }

    void add(int n1,double n2){
        double res = n1+n2;
    }
}


class OOPS3_1 {

    public static void main(String[] args){

        int x1 = 2;
        int x2 = 5;
        double x3 = 4.5;



        // creating object

        addition cal = new addition();

        System.out.println(cal.add(x1,x2));
        System.out.println(cal.add(x1,x2,x3));
    }
}

// method overloading = creating different methods with same name within same class but with different parameters.


