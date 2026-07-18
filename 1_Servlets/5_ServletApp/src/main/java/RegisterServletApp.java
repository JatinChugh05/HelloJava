

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;




@WebServlet("/Register")
public class RegisterServletApp extends HttpServlet {
       

    public RegisterServletApp() {
    	System.out.println("Servlet Object is internally created by Container ");
    }

	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("uname");
	    String ucity = request.getParameter("ucity");
	    System.out.println("Name " +name+ " City "+ ucity);


	    
//	    instead of writing the HTML code here we can redirect it to the jsp or html file whichever we want to 

	    // writer.println("Hello " + name);
	    // writer.println(" I know you're from " + ucity);
//
//	    writer.println("<html> <head> <title> Second App</title></head>");
//	    writer.println("<body bgcolor='cyan'> <h1><marquee> Welcome to our dynamic app </marquee></h1>");
//
//	    writer.println("<table>");
//	    writer.println("<tr> <th>NAME</th> <th>CITY</th> </tr>");
//	    writer.println("<tr><td> " + name + "</td> <td> " + ucity + "</td> </tr>");
//
//	    writer.println("</table></body>");
//	    writer.println("</html>");
	    
	    /// For redirecting the control to a particular file and we can do it that way ///
	    /// see now we are not printing anything directly in the server we are just handling the request and  redirecting it to particular jsp or html file.
	    response.sendRedirect("/5_ServletApp/success.jsp");
		
	}
}
