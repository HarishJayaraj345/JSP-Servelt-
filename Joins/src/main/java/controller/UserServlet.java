package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.CombinedData;
import service.UserService;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    UserService service = new UserService();

	    try {
	        service.primarytable();
	        service.secondarytable();

	        List<CombinedData> list = service.combinetable();
	        

	       
	        request.setAttribute("users", list);

	       
	        request.getRequestDispatcher("user.jsp")
	               .forward(request, response);

	    } catch (Exception e) {
	        throw new ServletException(e);
	    }
	}}