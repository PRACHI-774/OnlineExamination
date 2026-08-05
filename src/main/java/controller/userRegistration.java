package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/userRegistration")
public class userRegistration extends HttpServlet {

	// ================= SHOW FORM =================
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		// SUBJECT LIST FETCH
		List<String[]> subjects = new ArrayList<>();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/onlineexam",
					"root",
					"Prachi@12");

			PreparedStatement ps = conn.prepareStatement("SELECT subject_id, subject_name FROM subject");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				subjects.add(new String[]{rs.getString(1), rs.getString(2)});
			}

		} catch (Exception e) {
			out.println(e);
		}

		// HTML FORM
		

		// HTML FORM (IMPROVED UI)
		out.println("<html><head>");
		out.println("<script type=\"text/javascript\" src=\"js/Validation.js\"></script>");
		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

		out.println("<style>");
		out.println("body {");
		out.println("background: linear-gradient(rgba(0,0,0,0.6),rgba(0,0,0,0.6)), url('https://images.unsplash.com/photo-1523240795612-9a054b0db644') center/cover;");
		out.println("min-height:100vh; display:flex; align-items:center; justify-content:center; font-family:Arial; }");

		out.println(".card {");
		out.println("border-radius:18px; box-shadow:0 10px 30px rgba(0,0,0,0.4); backdrop-filter: blur(8px); background:rgba(255,255,255,0.95); }");

		out.println(".title {");
		out.println("font-weight:bold; color:#333; }");

		out.println(".btn-primary {");
		out.println("border-radius:10px; }");

		out.println("</style>");

		out.println("</head><body>");

		out.println("<div class='card p-4' style='width:420px;'>");

		out.println("<h3 class='text-center title mb-3'>🎓 Student Registration</h3>");

		out.println("<form action='userRegistration' method='post'>");

		// NAME
		out.println("<input id='n' name='student_name' class='form-control mb-2' placeholder='Enter Name' onkeyup='validateName()'>");
		out.println("<small id='nmsg'></small>");

		// EMAIL
		out.println("<input id='e' name='email' class='form-control mb-2' placeholder='Enter Email' onkeyup='validateEmail()'>");
		out.println("<small id='emsg'></small>");

		// PASSWORD
		out.println("<input id='p' type='password' name='password' class='form-control mb-2' placeholder='Enter Password' onkeyup='validatePassword()'>");
		out.println("<small id='pmsg'></small>");

		// SUBJECT
		out.println("<select class='form-control mb-2' name='subject_id'>");
		out.println("<option value=''>Select Subject</option>");

		for (String[] s : subjects) {
		    out.println("<option value='" + s[0] + "'>" + s[1] + "</option>");
		}
		out.println("</select>");

		// COURSE
		out.println("<input name='course' class='form-control mb-2' placeholder='Course'>");

		// CONTACT
		out.println("<input id='c' name='contact' class='form-control mb-2' placeholder='Contact' onkeyup='validateContact()'>");
		out.println("<small id='cmsg'></small>");

		// BUTTON
		out.println("<button class='btn btn-primary w-100 mt-2'>Register</button>");

		out.println("<div class='text-center mt-3'>");
		out.println("<span>Already Registered? </span>");
		out.println("<a href='userLogin' class='btn btn-outline-primary btn-sm'>Login</a>");
		out.println("</div>");
		out.println("</form>");
		out.println("</div>");

		out.println("</body></html>");}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String student_name = request.getParameter("student_name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String course = request.getParameter("course");
		String contact = request.getParameter("contact");
		String subject_id = request.getParameter("subject_id");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/onlineexam",
					"root",
					"Prachi@12");

			PreparedStatement stmt = conn.prepareStatement(
					"INSERT INTO student(student_name,email,password,course,contact,subject_id) VALUES(?,?,?,?,?,?)"
			);

			stmt.setString(1, student_name);
			stmt.setString(2, email);
			stmt.setString(3, password);
			stmt.setString(4, course);
			stmt.setString(5, contact);
			stmt.setString(6, subject_id);

			int value = stmt.executeUpdate();

			if (value > 0) {
				response.sendRedirect("userLogin");
			} else {
				out.println("<h2>Registration Failed</h2>");
			}

		} catch (Exception ex) {
			out.println(ex);
		}
	}
}