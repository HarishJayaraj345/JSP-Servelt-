package Sample;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Servelt1")
public class Servelt1 extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


		String str = request.getParameter("test"); //Extract the value
		

//		RequestDispatcher rd =	request.getRequestDispatcher("Servelt2");
//		rd.forward(request, response);
		
		HttpSession session = request.getSession();  //create if not exits
		session.setAttribute("test", str); // set the session 

	 response.sendRedirect("Servelt2");

	}

}
