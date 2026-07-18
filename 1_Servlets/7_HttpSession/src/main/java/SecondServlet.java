

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		System.out.println("Control in the second servlet");
		
		/// now similarly to use the data present in the first servlet we alo have to get session here and set value = false, measn we want to use the existing session,true = create a seperate new session
	      HttpSession session = request.getSession(false);
	      /// now we can use the data present in the first servlet
	      
	      String name = (String) session.getAttribute("name"); // here we are casting from Object to String
		  PrintWriter writer = response.getWriter();
		  writer.println("<h1> Response from Second Servlet </h1>" + "<h1>" +name+ "</h1>");
		  writer.close();
		
	}

}
