/// ------- we have created a class JdbcUtil, we have defined some general tasks we need such as :
/// loading drivers,setting up connection,closing the resources...


package com.telusko.jdbclearning;

import java.sql.*;

public class LaunchApp6 {

    public static void main(String[] args)  {

        /// Step 1 ->  /// load and register the driver class ///

        Statement statement = null;
        Connection connect = null;

        try {

            /// step 2
            connect = JdbcUtil.getConnection();

            /// Step 3 -> /// Creating a Statement ///
            statement = connect.createStatement();

            /// Step 4 -> /// Execute query ///
            String sql = "INSERT INTO studentInfo (id,sname,sage,scity) VALUES (3,'Rohit',17,'Pune')";
            int rowAffected = statement.executeUpdate(sql);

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
                JdbcUtil.closeConnection(connect,statement);
            }
            catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}
