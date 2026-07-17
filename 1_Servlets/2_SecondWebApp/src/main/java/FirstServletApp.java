

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class FirstServletApp
 */
@WebServlet("/firstServlet")
public class FirstServletApp extends HttpServlet {

       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FirstServletApp() {
        /// As there is no main method we have to make that FirstServlet constructor,so internally the object is created by the server
        System.out.println("Servler obj is created internally by the container in the server");
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		we use that request object when we want to take something from the client 
		// and firstly we have to get the data from the user so we will request
		
		String name = request.getParameter("uname"); // here user-name will be stored
		String ucity = request.getParameter("ucity");
		
		/// now we have to response back to the client using the printwriter's writer object & it sends text data to the client.  
		PrintWriter writer = response.getWriter();
		
//		writer.println("Hello "+name);
//		writer.println("I know you are from "+ucity);
		
		/// we can also write this under the HTML code 
		writer.println("<html> <head> <title> Second App</title></head>");
		writer.println("<body bgcolor='cyan'> <h1><marquee> Welcome to our dynamic app </marquee></h1>");
		writer.println("<table>");
		writer.println("<tr> <th>NAME</th> <th>CITY</th> </tr>");
		writer.println("<tr><td> " + name + "</td> <td> " + ucity + "</td> </tr>");
		writer.println("</table></body>");
 
		writer.println("</html>");
		
		// closing the resources back
		writer.close();
		
		
	}

}
