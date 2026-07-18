

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;




//Now using that FirstServlet we will just take the request from the client and from here dispatch it to the SecondServlet ,then the response will be given to client by the 2ndservlet

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {


	
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		System.out.println("COntrol in the first Servlet");
		

		/// through this we can pass the request to the 2nd servlet
		 RequestDispatcher reqDispatch = request.getRequestDispatcher("/SecondServlet");
		 
		 

//		 reqDispatch.forward(request, response);
		 
		 /// we can also dispatch the request using the Include method
		 reqDispatch.include(request,response);
		 
		 
		 /// this is we are doing to check just for the verification purpose that which servlet is responding back to the client 
		 
		  PrintWriter writer = response.getWriter();
		  writer.println("<h1> Response from First Servlet </h1>");
		  writer.close();
		  System.out.println("Control again in first server");
		  
		 /// so by running this on a server the output came -> from second sevlet confirms that are request dispatched successfully
		
		
	}

}

/// ==================== REQUEST DISPATCHER ====================

//RequestDispatcher is an interface provided by the Servlet API.
//
//It is used to transfer a request from one resource
//(Servlet, JSP, or HTML) to another resource on the server.
//
//It mainly provides two methods:
//
//1. forward()
//2. include()
//
//============================================================
//
//1) forward()
//
//forward() transfers the complete request and response
//to another resource.
//
//After forwarding, the current servlet stops executing,
//and the control is transferred completely to the next
//resource.
//
//Flow:
//
//Browser
//   |
//   | HTTP Request
//   v
//Servlet A
//   |
//forward()
//   |
//   v
//Servlet B / JSP
//   |
//   v
//HTTP Response
//   |
//Browser
//
//Example:
//
//RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
//rd.forward(request, response);
//
//Uses:
//
//• Login Success Page
//• Error Page
//• Redirecting request to another Servlet/JSP
//
//Important Points:
//
//• Control is completely transferred to the next resource.
//• The current servlet does not continue execution after forward().
//• The browser URL does NOT change because forwarding happens inside the server.
//• The same request and response objects are shared.
//
//============================================================
//
//2) include()
//
//include() includes the output of another resource into
//the current response.
//
//After the included resource finishes execution,
//the control comes back to the original servlet,
//which continues executing the remaining code.
//
//Flow:
//
//Browser
//   |
//   | HTTP Request
//   v
//Servlet A
//   |
//include()
//   |
//   v
//Servlet B / JSP
//   |
//(Returns)
//   |
//Servlet A continues
//   |
//   v
//HTTP Response
//   |
//Browser
//
//Example:
//
//RequestDispatcher rd = request.getRequestDispatcher("header.jsp");
//rd.include(request, response);
//
//Uses:
//
//• Common Header
//• Footer
//• Navigation Menu
//• Reusable JSP Components
//
//Important Points:
//
//• Control returns to the original servlet after include().
//• Both resources contribute to the final response.
//• The browser URL does NOT change.
//• The same request and response objects are shared.
//
//============================================================
//
//Difference Between forward() and include()
//
//forward()
//
//• Transfers complete control to another resource.
//• Current servlet stops executing.
//• Used when another page should generate the complete response.
//• Browser URL remains the same.
//
//include()
//
//• Includes another resource's output.
//• Control returns to the original servlet.
//• Used to reuse common components like header, footer, and menu.
//• Browser URL remains the same.
//
//============================================================
//
//Easy Trick to Remember
//
//forward()  -> "Take Over"
//              The next resource handles the entire response.
//
//include()  -> "Add This Too"
//              The next resource adds its output,
//              then control comes back to the original servlet.

//============================================================