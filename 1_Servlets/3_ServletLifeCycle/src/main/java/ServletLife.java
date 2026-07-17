

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/ServletLife")
public class ServletLife extends HttpServlet {
	
	static {
		System.out.println("Server is loaded....");
	}
	
	public ServletLife() {
		System.out.println("Server obj is created");
	}
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Server is initialized");
	}


	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Service method to handle http request and to response back");
	}
	
	public void destroy() {
		
	}
	

}
/// ==================== SERVLET LIFE CYCLE ====================

//Servlet Life Cycle consists of 4 main stages:
//
//1. Loading
//2. Instantiation
//3. Initialization
//4. Request Processing
//5. Destruction
//
//------------------------------------------------------------
//
//1) Loading (Class Loading)
//
//- When the first request comes to the servlet (or during server startup if loadOnStartup is used), Tomcat loads the servlet class into memory.
//- During class loading, the static block is executed.
//- The static block is executed only once.
//
//Example:
//static {
//    System.out.println("Servlet class loaded");
//}
//
//------------------------------------------------------------
//
//2) Instantiation (Object Creation)
//
//- After loading the class, Tomcat creates one object of the servlet.
//- The servlet constructor is called.
//- The constructor is executed only once.
//
//Example:
//public ServletLife() {
//    System.out.println("Servlet object created");
//}
//
//------------------------------------------------------------
//
//3) Initialization
//
//- After creating the servlet object, Tomcat calls init(ServletConfig config).
//- This method is executed only once during the servlet's lifetime.
//- It is used for one-time initialization tasks such as:
//    • Reading configuration
//    • Creating database connections
//    • Allocating resources
//
//Example:
//public void init(ServletConfig config) {
//    System.out.println("Servlet initialized");
//}
//
//------------------------------------------------------------
//
//4) Request Processing
//
//- Whenever a client sends an HTTP request, Tomcat calls the service() method.
//- service() processes the request and sends the response back to the client.
//- This method is executed for every request.
//
//Example:
//protected void service(HttpServletRequest request,
//                       HttpServletResponse response) {
//    System.out.println("Handling client request");
//}
//
//------------------------------------------------------------
//
//5) Destruction
//
//- When Tomcat shuts down or removes the servlet, it calls destroy().
//- This method is executed only once.
//- It is used to release resources such as:
//    • Closing database connections
//    • Closing files
//    • Cleaning up resources
//
//Example:
//public void destroy() {
//    System.out.println("Servlet destroyed");
//}
//
//------------------------------------------------------------
//
//Execution Order (First Request)
//
//1. Class Loading
//2. Static Block
//3. Constructor
//4. init()
//5. service()
//
//Output:
//
//Servlet class loaded
//Servlet object created
//Servlet initialized
//Handling client request
//
//------------------------------------------------------------
//
//Execution Order (Second, Third, Fourth... Requests)
//
//service()
//
//Only the service() method is executed for every new request.
//
//------------------------------------------------------------
//
//Execution Order (When Server Stops)
//
//destroy()
//
//------------------------------------------------------------
//
//Summary
//
//Static Block  -> Executes only once (when class is loaded)
//Constructor   -> Executes only once (object creation)
//init()        -> Executes only once (initialization)
//service()     -> Executes for every client request
//destroy()     -> Executes only once (before servlet is removed)

============================================================