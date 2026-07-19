

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/Register")
public class Register extends HttpServlet {

	
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Control in Servlet");

	    String uname = request.getParameter("uname");
	    String email = request.getParameter("email");
	    String upassword = request.getParameter("password");
	    String ucity = request.getParameter("ucity");
	   
	    /// now we have to insert that data into the Table Servlet_personalinfo present in the telusko_dbc for that we have to add the mysql-connector jar file as well in the Deployment AAssembly
	     
	    try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			 /// here we have to enter these parameters to establish the connection

	        String url = "jdbc:mysql://localhost:3306/telusko_db";
	        String user = "jatin";
	        String pass =  "Jatin@6116";
	        Connection connect = DriverManager.getConnection(url,user,pass);
	        
	        /// creating statement object
	        PreparedStatement pstmnt = connect.prepareStatement("INSERT INTO Servlet_personalinfo (uname,email,upassword,ucity) VALUES (?,?,?,?)");
	        

	        pstmnt.setString(1,uname);
	        pstmnt.setString(2,email);
	        pstmnt.setString(3,upassword);
	        pstmnt.setString(4,ucity);

	        int rowAffected = pstmnt.executeUpdate();
	        
	        PrintWriter writer  = response.getWriter();

           /// Process the result ///
            if(rowAffected != 0){
               writer.println("<h1> Registartion Successfull! </h1>");
            }
            else{
               writer.println("<h1> Registartion Failed! </h1>");
            }
            
            pstmnt.close();
            connect.close();
		}
	    catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
	    catch (SQLException e) {
			e.printStackTrace();
		}
	    
	}

}
