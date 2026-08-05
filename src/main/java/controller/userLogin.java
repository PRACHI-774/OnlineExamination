package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/userLogin")
public class userLogin extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// FIRST TIME PAGE OPEN
		if (email == null && password == null) {

			showLoginPage(out, false);
			return;
		}

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/onlineexam",
					"root",
					"Prachi@12");

			PreparedStatement stmt = conn.prepareStatement(
					"SELECT * FROM student WHERE email=? AND password=?");

			stmt.setString(1, email);
			stmt.setString(2, password);

			ResultSet rs = stmt.executeQuery();

			// LOGIN SUCCESS
			if(rs.next())
			{
				HttpSession session = request.getSession();

				session.setAttribute("student_id", rs.getInt("student_id"));
				session.setAttribute("student_name", rs.getString("student_name"));

				
				session.setAttribute("subject_id", rs.getInt("subject_id"));

				response.sendRedirect("StudentHome");
			}

			// LOGIN FAILED
			else {

				showLoginPage(out, true);
			}

		} catch (Exception e) {

			out.println("<h3 style='color:red;'>Error : " + e.getMessage() + "</h3>");
		}
	}

	// LOGIN PAGE METHOD
	public void showLoginPage(PrintWriter out, boolean showError) {

		out.println("<html>");
		out.println("<head>");
		out.println("<title>Login</title>");

		out.println("<style>");

		out.println("body{");
		out.println("background:url('https://images.unsplash.com/photo-1523240795612-9a054b0db644') no-repeat center center/cover;");
		out.println("font-family:Arial;");
		out.println("height:100vh;");
		out.println("display:flex;");
		out.println("justify-content:center;");
		out.println("align-items:center;");
		out.println("}");

		out.println(".box{");
		out.println("background:rgba(0,0,0,0.7);");
		out.println("padding:30px;");
		out.println("border-radius:15px;");
		out.println("color:white;");
		out.println("width:300px;");
		out.println("text-align:center;");
		out.println("}");

		out.println("input{");
		out.println("width:100%;");
		out.println("padding:10px;");
		out.println("margin:10px 0;");
		out.println("border:none;");
		out.println("border-radius:8px;");
		out.println("}");

		out.println("button{");
		out.println("width:100%;");
		out.println("padding:10px;");
		out.println("background:#00d4ff;");
		out.println("border:none;");
		out.println("border-radius:8px;");
		out.println("color:black;");
		out.println("font-weight:bold;");
		out.println("cursor:pointer;");
		out.println("}");

		out.println("</style>");

		out.println("</head>");

		out.println("<body>");

		out.println("<div class='box'>");

		out.println("<h2>Login</h2>");

		// ERROR MESSAGE ONLY WHEN LOGIN FAILS
		if (showError) {

			out.println("<p style='color:red;'>Invalid Email or Password</p>");
		}

		out.println("<form action='userLogin' method='post'>");

		out.println("<input type='text' name='email' placeholder='Enter Email' required>");

		out.println("<input type='password' name='password' placeholder='Enter Password' required>");

		out.println("<button type='submit'>Login</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}