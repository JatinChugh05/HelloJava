/// ------------------------------- UPDATING THE DATA ------------------------------------ ///

package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class LaunchApp2 {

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
        /// update

        String sql = "UPDATE studentInfo SET sage = 24 WHERE id =2";
        int rowAffected = statement.executeUpdate(sql);

        if(rowAffected == 0){
            System.out.println("Unable to update the data");
        }
        else{
            System.out.println("Data Updated successfully!");
        }



        /// Step 5 -> /// Process the result ///

        /// Step 6 -> /// Close the resources  ///
        statement.close();
        connect.close();
    }
}
