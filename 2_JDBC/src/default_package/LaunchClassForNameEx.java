package default_package;

import com.mysql.cj.jdbc.Driver;

import java.sql.DriverManager;
import java.sql.SQLException;

public class LaunchClassForNameEx {

    public static void main(String[] args) throws ClassNotFoundException, SQLException, InstantiationException, IllegalAccessException {
        /// see here we use that class.forname just to load the class
        /// see here during the class loading of demo , the static block automatically gets executes
        Class.forName("default_package.Demo");

        /// if we also want to load the non static block also then we can do that
//        Class.forName("default_package.Demo").newInstance();

        /// similarly we loaded the driver class in which the static block automatically executes
        /// and the implementation which is implemented by database company we get that

        /// we can also register the driver class like this as well
        /// the only difference is here we are manually loading the class
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

    }
}

class Demo{

    static {
        System.out.println("Static Block");
    }

    {
        System.out.println("Instance Block ==> Non Static");
    }


}
