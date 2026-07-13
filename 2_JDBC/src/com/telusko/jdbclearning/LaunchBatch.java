package com.telusko.jdbclearning;

import java.sql.*;
import java.util.Scanner;

public class LaunchBatch {

    public static void main(String[] args)  {

        /// Step 1 ->  /// load and register the driver class ///

        Statement statement = null;
        Connection connect = null;
        PreparedStatement pstatement = null;

        try {

            /// step 2
            connect = JdbcUtil.getConnection();

            /// Step 3 & 4 -> /// Creating a Statement and a Query
            /// Now if we want to execute multiple updates at a time with a single query then we can use the addBatch() method
            /// this method works only for the NON-SELECT Queries (insertion,deletion,update)

            String sql = "UPDATE studentInfo SET sage = ? WHERE id =?";
            pstatement = connect.prepareStatement(sql);

            pstatement.setInt(1,20);
            pstatement.setInt(2,1);
            pstatement.addBatch();

            pstatement.setInt(1,24);
            pstatement.setInt(2,3);
            pstatement.addBatch();

            pstatement.setInt(1,16);
            pstatement.setInt(2,5);
            pstatement.addBatch();

           int [] totalrows =  pstatement.executeBatch(); /// it will return the int arr[] to give the number of rows affected
           for(int i=0;i<totalrows.length;i++){
               System.out.println(i);
           }

            /// Step 5 -> /// Process the result ///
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


