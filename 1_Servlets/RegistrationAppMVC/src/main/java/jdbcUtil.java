
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class jdbcUtil {
	
    static {
        /// Step 1 ->  /// load and register the driver class ///
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /// This static method will return the connection object
    public static Connection getConnection() throws SQLException {

        /// Step 2 -> /// Establish the connection ///

        String url = "jdbc:mysql://localhost:3306/telusko_db";
        String user = "jatin";
        String pass = "Jatin@6116";
        return DriverManager.getConnection(url, user, pass);
    }

    /// This static method will help close the connection

    public static void  closeConnection(Connection connect, Statement statement) throws SQLException {
    	
    	if(statement != null) {
        statement.close();
    	}
    	
    	if(connect != null) {
        connect.close();
    	}
    }

}
