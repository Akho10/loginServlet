package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DashboardServlet
 */
@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DashboardServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		String email = request.getParameter("email");
		
		
		if((session == null) || (session.getAttribute("email")== null)) {
			
			response.sendRedirect("login.html");
			return;
		}
		
		 email = (String)session.getAttribute("email");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("</br><h2>Welcome to Zep dashboard " + email + "</h2></br></br>");
		out.println("<a href='logout'>Logout</a>");
		
	}

}
