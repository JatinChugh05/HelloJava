/// ------------------------------- DELETING THE DATA ------------------------------------ ///

package com.telusko.jdbclearning;

import java.sql.*;

public class LaunchApp4 {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        /// Step 1 ->  /// load and register the driver class ///

        Class.forName("com.mysql.cj.jdbc.Driver");

        /// Step 2 -> /// Establish the connection ///

        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "jatin";
        String pass =  "Jatin@6116";
        Connection connect = DriverManager.getConnection(url,user,pass);

        /// Step 3 -> /// Creating a Statement ///
        Statement statement = connect.createStatement();

        /// Step 4 -> /// Execute query ///

        String sql = "DELETE FROM studentInfo WHERE id = 2";
        int rowsAffected = statement.executeUpdate(sql);


        if(rowsAffected == 0){
            System.out.println("Failed to delete the Record");
        }
        else{
            System.out.println("Record deleted successfully!");
        }

        /// Step 5 -> /// Process the result ///

        /// Step 6 -> /// Close the resources  ///

        statement.close();
        connect.close();
    }
}

/// till now --> we have executeUpdate method to handle the non-select methods
///          --> for non-select methods we have executeQuery method to handle that

//// But we do have a single function for that as well

/// execute()
/// returns true if we write the Retrieval query
/// returns false if we write the Non-select query