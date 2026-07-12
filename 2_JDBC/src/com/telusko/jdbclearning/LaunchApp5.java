/// till now --> we have executeUpdate method to handle the non-select methods
///          --> for non-select methods we have executeQuery method to handle that

//// But we do have a single function for that as well

/// execute()
/// returns true if we write the Retrieval query
/// returns false if we write the Non-select query

package com.telusko.jdbclearning;

import java.sql.*;

public class LaunchApp5 {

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

        String sql = "SELECT * FROM studentInfo";
        Boolean status = statement.execute(sql);

        /// Step 5 -> /// Process the result ///

        if(status){
            /// SELECT
             System.out.println("IF Block");
             ResultSet rs  = statement.getResultSet(); /// this will help store the tables we get from DB
            while (rs.next()){
                System.out.println(rs.getInt("id")+" " +rs.getString("sname")+ " " +rs.getInt("sage")+" " +rs.getString("scity"));
            }
        }

        else{
            System.out.println("Else  Block");
            /// INSERT,UPDATE,DELETE
            int rowAffected = statement.getUpdateCount();

            if(rowAffected == 0){
                System.out.println("Operation failed!");
            }
            else{
                System.out.println("Operation successfull");
            }
        }

        /// Step 6 -> /// Close the resources  ///

        statement.close();
        connect.close();
    }
}
