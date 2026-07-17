

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ServletApp")
public class ServletApp extends HttpServlet {


	/// here we can just change the method name from doGet to doPost
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Control in servlet/controller");
		/// Collecting the data from client
		String name = request.getParameter("uname");
		String ucity = request.getParameter("ucity");
		
		if(name.equals("Rohan") && ucity.equals("Pune")) {
			
			System.out.println("Success ! he is the right rohan logged in");
		}
		
		else {
			System.out.println("Diff rohan logged in");
		}
		
	}

}


/// A GET request is used to retrieve (fetch) data from the server.

//Examples:
//
//Opening a website
//Searching on Google
//Viewing a user's profile
//Reading products from Amazon
//
//Example URL:
//
//http://localhost:8080/search?name=Jatin
//
//Notice that the data (name=Jatin) appears in the URL.
//
//Characteristics:
//
//Used for reading data.
//Parameters are visible in the URL.
//Can be bookmarked.
//Can be refreshed safely because it shouldn't change server data.



