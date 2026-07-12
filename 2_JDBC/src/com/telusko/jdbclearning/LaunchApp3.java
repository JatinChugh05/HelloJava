/// ------------------------------- RETRIEVING THE DATA ------------------------------------ ///

package com.telusko.jdbclearning;

import java.sql.*;

public class LaunchApp3 {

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
        ResultSet rs = statement.executeQuery(sql); /// here the return type is resultset, used for managing the tables we get from DB

        while (rs.next()){  /// here writing rs.get method 4 times because we have 4columns in DB (id,sname,sage,scity)
//            System.out.println(rs.getInt(1)+" " +rs.getString(2)+ " " +rs.getInt(3)+" " +rs.getString(4));
            /// we can also do it like that
            System.out.println(rs.getInt("id")+" " +rs.getString("sname")+ " " +rs.getInt("sage")+" " +rs.getString("scity"));
        }



        /// Step 5 -> /// Process the result ///

        /// Step 6 -> /// Close the resources  ///

        rs.close();
        statement.close();
        connect.close();
    }
}
