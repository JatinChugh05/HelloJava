

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/Register")
public class Register extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
		
		String uname = request.getParameter("uname");
		String emailId = request.getParameter("email");
		String upassword = request.getParameter("password");
		String ucity = request.getParameter("ucity");
		
		/// Now here this is the Servlet which handles the request and further dispatch the request to the suitable file
		/// now we can inject the value into the model object which we get from the user in the servlet so that later model can save that to the DB
		
		/// now the user data has reached the MODEL
		Model model = new Model();
		model.setUname(uname);
		model.setEmail(emailId);
		model.setUpassword(upassword);
		model.setUcity(ucity);
		
		/// Creating Session so the required data can be used easily anywhere in the package
		HttpSession session = request.getSession();
		session.setAttribute("name", uname);
		
		/// now to get back the response from the model we can do it like that 
		int row = model.register();		 
		if(row == 0) {
			/// redirect to the failed view page
			response.sendRedirect("/RegistrationAppMVC/failure.jsp");
		}
		
		else {
			// redirect to the success view page
			response.sendRedirect("/RegistrationAppMVC/success.jsp");
		}
	}

}


///// ==================== MVC ARCHITECTURE ====================
//
//MVC stands for:
//
//M -> Model
//V -> View
//C -> Controller
//
//MVC is a software design pattern used to separate
//the Business Logic, User Interface, and Data of
//a web application into different components.
//
//This separation makes the application easier to
//develop, maintain, and modify.
//
//============================================================
//
//Components of MVC
//
//1) Model
//
//• Represents the application's data and business logic.
//• Interacts with the database.
//• Retrieves, stores, updates, and deletes data.
//
//Examples:
//
//• JavaBeans
//• Hibernate
//• JDBC
//• DAO Classes
//
//------------------------------------------------------------
//
//2) View
//
//• Responsible for displaying data to the user.
//• Contains the User Interface (UI).
//• Does not contain business logic.
//
//Examples:
//
//• JSP
//• HTML
//• CSS
//
//------------------------------------------------------------
//
//3) Controller
//
//• Acts as the bridge between Model and View.
//• Receives the client's request.
//• Calls the Model to perform business logic.
//• Sends the result to the View for display.
//
//Example:
//
//• Servlet
//
//============================================================
//
//MVC Flow
//
//Browser
//    |
//    | Request
//    v
//Controller (Servlet)
//    |
//    | Calls
//    v
//Model (Hibernate/JDBC)
//    |
//    | Fetches Data
//    v
//Database
//    |
//    | Returns Data
//    v
//Model
//    |
//    v
//Controller
//    |
//    | Forwards Data
//    v
//View (JSP)
//    |
//    | HTML Response
//    v
//Browser
//
//============================================================
//
//Easy Trick to Remember
//
//Model      -> Data + Business Logic
//View       -> User Interface (Display)
//Controller -> Controls the flow between Model and View
//
//============================================================