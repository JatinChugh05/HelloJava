
interface Calc{
    int sum(int a,int b);
}

class Algebra implements Calc{

    public int sum(int a,int b){
        return a + b;
    }
}


public class LAMBDA_EXPRESSION_4 {

    public static void main(String[] args) {

        Calc cal = (a,b) -> a + b +1;

       int res =  cal.sum(8,6);
       System.out.println(res);

    }
}
