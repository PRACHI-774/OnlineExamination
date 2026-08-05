package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ProfileSTD")
public class ProfileSTD extends HttpServlet {
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession(false);

		if (session != null) {

			int id = (Integer) session.getAttribute("student_id");

			String name =
					(String) session.getAttribute("student_name");

			String email =
					(String) session.getAttribute("email");

			out.println("<html>");
			out.println("<head>");

			out.println("<title>Student Profile</title>");

			out.println("<style>");

			out.println("body{");
			out.println("margin:0;");
			out.println("padding:0;");
			out.println("font-family:Arial;");
			out.println("background:#f2f2f2;");
			out.println("}");

			out.println(".navbar{");
			out.println("background:#222;");
			out.println("padding:15px;");
			out.println("color:white;");
			out.println("display:flex;");
			out.println("justify-content:space-between;");
			out.println("}");

			out.println(".profile{");
			out.println("width:400px;");
			out.println("margin:auto;");
			out.println("margin-top:80px;");
			out.println("background:white;");
			out.println("padding:30px;");
			out.println("border-radius:10px;");
			out.println("box-shadow:0px 0px 10px gray;");
			out.println("text-align:center;");
			out.println("}");

			out.println(".profile img{");
			out.println("width:120px;");
			out.println("height:120px;");
			out.println("border-radius:50%;");
			out.println("}");

			out.println(".profile h2{");
			out.println("color:#333;");
			out.println("}");

			out.println(".profile p{");
			out.println("font-size:18px;");
			out.println("}");

			out.println(".logout{");
			out.println("text-decoration:none;");
			out.println("background:red;");
			out.println("color:white;");
			out.println("padding:10px 20px;");
			out.println("border-radius:5px;");
			out.println("}");

			out.println("</style>");

			out.println("</head>");

			out.println("<body>");

			out.println("<div class='navbar'>");
			out.println("<h2>Online Exam System</h2>");
			out.println("<a class='logout' href='studenthome.html'>Back</a>");
			out.println("</div>");

			out.println("<div class='profile'>");

			out.println("<img src='https://cdn-icons-png.flaticon.com/512/3135/3135715.png'>");

			out.println("<h2>Welcome " + name + "</h2>");

			out.println("<hr>");

			out.println("<p><b>Student ID :</b> " + id + "</p>");

			out.println("<p><b>Name :</b> " + name + "</p>");

			out.println("<p><b>Email :</b> " + email + "</p>");

			out.println("</div>");

			out.println("</body>");
			out.println("</html>");

		} else {

			response.sendRedirect("studenthome.html");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
