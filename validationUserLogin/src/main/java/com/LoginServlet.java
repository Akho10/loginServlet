package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		
		if((email.equals("zepUser@gmail.com"))&& (password.equals("@zepPass2"))) {
			HttpSession session = request.getSession();
			session.setAttribute("email",email);
			//RequestDispatcher rd = request.getRequestDispatcher("dashboard");
			//rd.include(request, response);
			response.sendRedirect("dashboard");
			return;
		}
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("Invalid username or password. Please try again.");
	}

}
