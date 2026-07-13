/// Till now,we have created the statement using the CreateStatement method where anything we are inserting into table
/// is that we have to write that in the code during the compilation time,we are not able to give the values
/// during the runtime
///
/// to overcome that problem we are going to use the PrepareStatement method where we can do that thing


package com.telusko.jdbclearning;

import java.sql.*;
import java.util.Scanner;

public class LaunchApp7 {

    public static void main(String[] args)  {

        /// Step 1 ->  /// load and register the driver class ///

        Statement statement = null;
        Connection connect = null;
        PreparedStatement pstatement = null;

        try {

            /// step 2
            connect = JdbcUtil.getConnection();

            /// Step 3 & 4 -> /// Creating a Statement and executing the query

            String sql = "INSERT INTO studentInfo (id,sname,sage,scity) VALUES (?,?,?,?)";
            pstatement = connect.prepareStatement(sql);

            System.out.println("Please enter the following details to be stored in DB");
            Scanner scan = new Scanner(System.in);

            System.out.println("Enter your id");
            Integer id = scan.nextInt();

            System.out.println("Enter your name");
            String name = scan.next();

            System.out.println("Enter your age");
            Integer age = scan.nextInt();

            System.out.println("Enter your city");
            String city = scan.next();

            /// now after taking the user input we can do like that to put the data in the statement

            pstatement.setInt(1,id);
            pstatement.setString(2,name);
            pstatement.setInt(3,age);
            pstatement.setString(4,city);



            int rowAffected = pstatement.executeUpdate();

            /// Step 5 -> /// Process the result ///
            if(rowAffected == 0){
                System.out.println("Unable to insert the data");
            }
            else{
                System.out.println("Data inserted successfully!");
            }


        }

        catch (SQLException e){
            e.printStackTrace();
        }

        catch (Exception e){
            e.printStackTrace();
        }

        /// Step 6 -> /// Close the resources  ///

        finally {
            try {
                JdbcUtil.closeConnection(connect,pstatement); /// we can pass pstatement here because Statement interface is the Parent of PrepareStatement
            }
            catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}

/// Basic Difference between CreateStatement and Prepare statement

/// | **Statement (`createStatement()`)**                                         | **PreparedStatement (`prepareStatement()`)**                                                                                          |
/// | --------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
/// | Created using `createStatement()`.                                          | Created using `prepareStatement(sql)`.                                                                                                |
/// | The SQL query is **not fixed** while creating the object.                   | The SQL query is **fixed** when the object is created.                                                                                |
/// | **The same `Statement` object can execute multiple different SQL queries.** | **One `PreparedStatement` object is tied to one SQL query.** You can execute it multiple times by changing only the parameter values. |
/// | Does not support `?` placeholders.                                          | Supports `?` placeholders (parameters).                                                                                               |
/// | Values are usually concatenated into the SQL string.                        | Values are supplied using methods like `setInt()`, `setString()`, etc.                                                                |
/// | More vulnerable to SQL Injection.                                           | Protects against SQL Injection.                                                                                                       |
/// | The database parses and compiles the query every time it is executed.       | The query is prepared once and can be reused efficiently with different parameter values.                                             |
/// |Here the Query is compiled again and again by Compiled DB,when code executes | But here the Query is compiled only once as many times we can execute the code                                                              |


