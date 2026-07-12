/// ----------------------------- INSERTING THE DATA ------------------------------ ///

package com.telusko.jdbclearning;

/// now if we want to get all the interfaces without body then we have to import the required package
/// and for getting the body of the interfaces we have only the file loaded to the folder,but to load that in the current
/// project we have to load and register the driver

import java.sql.*;

public class LaunchApp1 {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        /// Step 1 ->  /// load and register the driver class ///
        /// implemented by particular  database company and that
        /// particular drive class has all the body of interfaces that we want to communicate with the database
        Class.forName("com.mysql.cj.jdbc.Driver");

        /// Step 2 -> /// Establish the connection ///
        /// in the driver manager class we have a static method get connection which returns the connection object,
        /// we can refer that connection object with the Connection Interface

        /// here we have to enter these parameters to establish the connection

        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "jatin";
        String pass =  "Jatin@6116";
        Connection connect = DriverManager.getConnection(url,user,pass);

        /// Step 3 -> /// Creating a Statement ///
///       Connection → Opens the communication channel with MySQL.
///       Statement → Sends SQL commands through that channel.
///       ResultSet → Brings back the data (for SELECT queries).

        Statement statement = connect.createStatement();

        /// Step 4 -> /// Execute query ///
        /// for non-select operations such as insertion,Update and deletion then we can go with this method

        String sql = "INSERT INTO studentInfo (id,sname,sage,scity) VALUES (2,'Rohit',18,'Bengaluru')";
        int rowAffected = statement.executeUpdate(sql); /// that method return type is int so it will return the no. of rows affected

        if(rowAffected == 0){
            System.out.println("Unable to insert the data");
        }
        else{
            System.out.println("Data inserted successfully!");
        }

        /// Step 5 -> /// Process the result ///

        /// Step 6 -> /// Close the resources  ///
        statement.close();
        connect.close();

    }

}
