package Login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/App")
public class App extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
        response.setContentType("text/html");
		String uname = request.getParameter("u");
		String pass  = request.getParameter("p");

		if ("raj".equalsIgnoreCase(uname) && "3456".equals(pass)) {
			RequestDispatcher rd = request.getRequestDispatcher("Admin.jsp");
			rd.forward(request, response);
		}
		else {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");

				String url = "jdbc:mysql://localhost:3306/jdbc";
				String user = "root";
				String password = "4040";

				Connection con = DriverManager.getConnection(url, user, password);

				String query = "SELECT * FROM Users WHERE name=? AND password=?";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1, uname);
				ps.setString(2, pass);

				ResultSet rs = ps.executeQuery();

				if (rs.next()) {
					RequestDispatcher rd = request.getRequestDispatcher("user.jsp");
					rd.forward(request, response);
				} else {
					PrintWriter out = response.getWriter();
					out.println("<h>Invalid user!</h>");
					RequestDispatcher rd = request.getRequestDispatcher("index.html");
					rd.include(request, response);
				}

				con.close();

			} catch (Exception e) {
				throw new ServletException(e);
			}
		}
	}
}
