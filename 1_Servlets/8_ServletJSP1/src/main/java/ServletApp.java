

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ServletApp")
public class ServletApp extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

//	    instead of writing the HTML code here we can redirect it to the jsp or html file whichever we want to 
		
		String name = request.getParameter("uname");
		String ucity = request.getParameter("ucity");

		PrintWriter writer = response.getWriter();
	    // writer.println("Hello " + name);
	    // writer.println(" I know you're from " + ucity);

	    writer.println("<html> <head> <title> Second App</title></head>");
	    writer.println("<body bgcolor='cyan'> <h1><marquee> Welcome to our dynamic app </marquee></h1>");

	    writer.println("<table>");
	    writer.println("<tr> <th>NAME</th> <th>CITY</th> </tr>");
	    writer.println("<tr><td> " + name + "</td> <td> " + ucity + "</td> </tr>");
//
	    writer.println("</table></body>");
	    writer.println("</html>");
	}

}


/// <!-- ==================== JAVA SERVER PAGES (JSP) ====================

//What is JSP?
//
//JSP (JavaServer Pages) is a server-side technology used to create
//dynamic web pages by embedding Java code inside HTML.
//
//Instead of writing HTML inside Java (as in Servlets),
//JSP allows us to write Java code inside an HTML page.
//
//============================================================
//
//Why was JSP introduced?
//
//Before JSP, Servlets were used to generate dynamic web pages.
//
//However, writing HTML using Servlets was difficult because
//every HTML tag had to be written using PrintWriter.
//
//Example (Servlet):
//
//PrintWriter out = response.getWriter();
//
//out.println("<html>");
//out.println("<body>");
//out.println("<h1>Welcome Jatin</h1>");
//out.println("</body>");
//out.println("</html>");
//
//As the web page becomes larger, writing hundreds of
//out.println() statements becomes difficult to read,
//write, and maintain.
//
//To solve this problem, JSP was introduced.
//
//============================================================
//
//Example of JSP
//
//Instead of writing HTML inside Java,
//
//We simply write Java inside HTML.
//
//Example:
//
//<html>
//<body>
//
//<h1>Welcome <%= "Jatin" %></h1>
//
//</body>
//</html>
//
//This is much cleaner, simpler, and easier to maintain.
//
//============================================================
//
//Why do we use JSP?
//
//JSP is mainly used for the Presentation Layer (View)
//of a web application.
//
//It is used to:
//
//• Display dynamic data.
//• Reduce the amount of PrintWriter code.
//• Separate Business Logic from User Interface.
//• Create dynamic web pages based on user input or database data.
//
//============================================================
//
//Servlet vs JSP
//
//Servlet
//
//• Java Class
//• Used for Business Logic
//• Difficult to write HTML
//• Acts as Controller
//
//JSP
//
//• HTML page containing Java code
//• Used for Presentation (UI)
//• Easy to write HTML
//• Acts as View
//
//============================================================
//
//How JSP Works
//
//When a browser requests a JSP page, it is NOT executed directly.
//
//Tomcat first converts the JSP into a Servlet.
//
//Then it compiles the generated Servlet into a .class file.
//
//Finally, the Servlet is executed and the generated HTML
//response is sent back to the browser.
//
//Flow:
//
//Browser
//    |
//    | Request
//    v
//Tomcat
//    |
//    v
//JSP
//    |
//(Tomcat converts JSP into Servlet)
//    |
//Compiled into .class file
//    |
//Servlet Executes
//    |
//HTML Response
//    |
//Browser
//
//============================================================
//
//Real-Life Flow
//
//Suppose a user logs into a website.
//
//Browser
//     |
//     | Login Request
//     v
//Servlet
//     |
//Checks Database
//     |
//     v
//JSP
//     |
//Displays:
//
//Welcome Jatin
//Your Orders
//Your Profile
//
//     |
//     v
//Browser
//
//Here,
//
//Servlet -> Performs Processing (Controller)
//
//JSP -> Displays the Result (View)
//
//============================================================
//
//One-Line Definition (Exam)
//
//JSP (JavaServer Pages) is a server-side technology used
//to create dynamic web pages by embedding Java code
//inside HTML. It is mainly used for the Presentation
//Layer (View) of a web application.
//
//============================================================
//
//Easy Trick to Remember
//
//Servlet  -> Brain 🧠
//            Handles requests and performs business logic.
//
//JSP      -> Face 🖥️
//            Displays the result to the user.
//
//============================================================ -->









//==================== JSP TAGS / SCRIPTING ELEMENTS ====================
//
//JSP provides special tags called Scripting Elements
//to insert Java code into an HTML page.
//
//There are three major scripting elements:
//
//1. Declaration Tag
//2. Scriptlet Tag
//3. Expression Tag
//
//============================================================
//
//1) Declaration Tag
//
//Syntax:
//
//<%! Java Code %>
//
//Purpose:
//
//• Used to declare variables and methods.
//• The declared variables become instance variables of the generated Servlet.
//• The declared methods become methods of the generated Servlet.
//
//Example:
//
//<%!
//    int count = 0;
//
//    public int square(int n){
//        return n * n;
//    }
//%>
//
//============================================================
//
//2) Scriptlet Tag
//
//Syntax:
//
//<% Java Code %>
//
//Purpose:
//
//• Used to write Java statements.
//• Can contain loops, conditions, variable declarations, etc.
//• The code is placed inside the service() method of the generated Servlet.
//
//Example:
//
//<%
//    int a = 10;
//    int b = 20;
//
//    out.println(a + b);
//%>
//
//Another Example:
//
//<%
//    for(int i = 1; i <= 5; i++){
//        out.println(i);
//    }
//%>
//
//============================================================
//
//3) Expression Tag
//
//Syntax:
//
//<%= Expression %>
//
//Purpose:
//
//• Used to display the value of an expression.
//• No semicolon (;) is required.
//• Automatically prints the result to the browser.
//
//Example:
//
//<%= "Welcome Jatin" %>
//
//Example:
//
//<%= 10 + 20 %>
//
//Example:
//
//<%= new java.util.Date() %>
//
//============================================================
//
//Difference Between JSP Scripting Elements
//
//Declaration Tag (<%! %>)
//
//• Used to declare variables and methods.
//• Becomes part of the Servlet class.
//• Executed when the Servlet object exists.
//
//------------------------------------------------------------
//
//Scriptlet Tag (<% %>)
//
//• Used to write Java statements.
//• Becomes part of the service() method.
//• Executes for every client request.
//
//------------------------------------------------------------
//
//Expression Tag (<%= %>)
//
//• Used to print values directly to the browser.
//• No need to write out.println().
//• Automatically displays the result.
//
//============================================================
//
//Easy Trick to Remember
//
//<%! %>  -> Declare
//           Variables and Methods
//
//<% %>   -> Perform
//           Java Logic (if, for, while, etc.)
//
//<%= %>  -> Print
//           Display Output to Browser
//
//============================================================









// ==================== SERVLET vs JSP ====================

//1) Redeployment
//
//Servlet
//
//• Whenever we modify the source code of a Servlet,
//  the Servlet must be recompiled and redeployed
//  on the server before the changes take effect.
//
//JSP
//
//• Whenever we modify a JSP page, there is no need
//  to manually compile or redeploy it.
//• Tomcat automatically detects the changes,
//  converts the updated JSP into a Servlet again,
//  compiles it, and executes it.
//
//------------------------------------------------------------
//
//2) Implicit Objects
//
//Servlet
//
//• There are NO implicit objects.
//• We have to use the objects provided as method
//  parameters or create required objects manually.
//
//Example:
//
//protected void service(HttpServletRequest request,
//                       HttpServletResponse response)
//
//Here, request and response are received as parameters.
//
//------------------------------------------------------------
//
//JSP
//
//• JSP provides several implicit objects automatically.
//• We do not have to create or declare them.
//
//Some commonly used implicit objects are:
//
//request
//response
//session
//application
//config
//out
//page
//pageContext
//exception
//
//Example:
//
//String name = request.getParameter("uname");
//
//out.println("Hello " + name);
//
//------------------------------------------------------------
//
//3) Execution Time
//
//Servlet
//
//Browser
//    |
//    v
//Tomcat
//    |
//    v
//Servlet Executes
//    |
//    v
//Browser
//
//• Servlet is already compiled.
//• Tomcat directly executes the Servlet.
//• Therefore, response is generated faster.
//
//------------------------------------------------------------
//
//JSP
//
//Browser
//    |
//    v
//Tomcat
//    |
//    v
//JSP
//    |
//Converts JSP into Servlet
//    |
//Compiles Servlet
//    |
//Executes Servlet
//    |
//    v
//Browser
//
//• During the FIRST request, JSP takes slightly
//  more time because Tomcat first converts the
//  JSP into a Servlet and compiles it.
//
//• After the first request, the generated Servlet
//  is already available.
//
//• For subsequent requests, Tomcat directly
//  executes the compiled Servlet, so the
//  performance becomes almost the same as a
//  normal Servlet.
//
//------------------------------------------------------------
//
//Summary
//
//Servlet
//
//• Better for Business Logic
//• Requires recompilation/redeployment after changes
//• No implicit objects
//• Executes directly
//• Faster on the first request
//
//------------------------------------------------------------
//
//JSP
//
//• Better for Presentation (UI)
//• Automatically recompiles when modified
//• Provides implicit objects
//• First converted into a Servlet, then executed
//• Slightly slower only during the first request

//============================================================