

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
System.out.println("COntrol in the first Servlet");
		

        /// Collecting the user data
         String name = request.getParameter("uname"); // here user-name will be stored
         String ucity = request.getParameter("ucity");
         
		/// through this we can pass the request to the 2nd servlet
		 RequestDispatcher reqDispatch = request.getRequestDispatcher("/SecondServlet");
		 /// now along with the request dispatch we also want to pass the data to the other servlets ,we can do that using the session
		 
		  HttpSession session = request.getSession(); /// now we can add that data in the session which we want to use in the other servlets as well
		  session.setAttribute("name", name);
		  
//		  session.setMaxInactiveInterval(10000); /// means now we have access to that data in session only for a minute,that's just an example,have not used that anywhere
		 
		 reqDispatch.forward(request, response);
		 
		 /// we can also dispatch the request using the Include method
//		 reqDispatch.include(request,response);
		 
		 
		 /// this is we are doing to check just for the verification purpose that which servlet is responding back to the client 
		 
		  PrintWriter writer = response.getWriter();
		  writer.println("<h1> Response from First Servlet </h1>");
		  writer.close();
//		  System.out.println("Control again in first server");
		  
		 /// so by running this on a server the output came -> from second sevlet confirms that are request dispatched successfully
	}

}
