class Book_1{

    int pageNum;

    // using
    void display(){
        System.out.println("Java and inheritance is present in pageno:" + pageNum);
    }
}

// now we will want the privacy and some checks while setting the page no so we will keep it private in our Book_2 class

class Book_2{

   private int pageNum;

   // Setter Method  - for setting the value
    void setPageNum(int pgNo){

        if(pgNo >=0) {
            pageNum = pgNo;
        }
        else{
            System.out.println("kindly add non zero no");
        }
    }

    // Getter Method - for getting the value
    int getPageNum() {
        return pageNum;
    }

    void display(){
        System.out.println("Java and inheritance is present in pageno:" + pageNum);
    }
}


public class OOPS3_3 {

    public static void main(String[] args) {

        // now creating object
        // method 1 - in this any one can set  any value to the page number,but we want to keep some checks so we have
        // to make the pageNum as private

        Book_1 b = new Book_1();
        b.pageNum = 44;
        b.display();

        // method - 2 if here we want to set page no then we have to make a separate method for that in main class
        Book_2 c = new Book_2();

        // here if
//      c.pageNum = 45; // here it will give error because pageNum in private ib Book_2 class

        c.setPageNum( 45);
        c.display();

        System.out.println(c.getPageNum());

    }
}
