package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AddStudentModel;
import service.AddStudentService;
import service.AddStudentServiceimpl;

import java.io.IOException;


@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);

		int studentid = Integer.parseInt(request.getParameter("student_id"));
		String studentname = request.getParameter("student_name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String course = request.getParameter("course");
		String contact = request.getParameter("contact");
		String sub = request.getParameter("subject_id");

		int subjectid = (sub != null) ? Integer.parseInt(sub) : 0;

		out.println("<div class='container mt-5 bg-dark p-5 w-50'>");
		out.println("<form method='post'>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='hidden' name='sid' value='" + studentid + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='text' name='sname' value='" + studentname + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='text' name='semail' value='" + email + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='text' name='spassword' value='" + password + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='text' name='scourse' value='" + course + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='text' name='scontact' value='" + contact + "'/>");

		out.println("<input style='width:97%; display:block; margin-bottom:10px; padding:8px;' type='number' name='subjectid' value='" + subjectid + "'/>");

		out.println("<input style='width:97%; padding:10px; background-color:blue; color:white; border:none;' type='submit' name='s' value='Update Student'/>");

		out.println("</form>");
		out.println("</div>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int student_id = Integer.parseInt(request.getParameter("sid"));
		String student_name = request.getParameter("sname");
		String email = request.getParameter("semail");
		String password = request.getParameter("spassword");
		String course = request.getParameter("scourse");
		String contact = request.getParameter("scontact");
		int subject_id = Integer.parseInt(request.getParameter("subjectid"));

		AddStudentModel model = new AddStudentModel();

		model.setStudent_id(student_id);
		model.setStudent_name(student_name);
		model.setEmail(email);
		model.setPassword(password);
		model.setCourse(course);
		model.setContact(contact);
		model.setSubject_id(subject_id);

		AddStudentService service = new AddStudentServiceimpl();

		boolean result = service.isUpdateStudent(model);

		if(result)
		{
			response.sendRedirect("ViewStudent");
		}
		else
		{
			out.println("Update Failed");
		}
	}
}