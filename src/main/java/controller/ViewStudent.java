package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AddStudentModel;
import service.AddStudentService;
import service.AddStudentServiceimpl;

@WebServlet("/ViewStudent")
public class ViewStudent extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);

		out.println("<br/>");

		out.println("<div class='container'>");

		out.println("<table class='table table-striped table-bordered'>");

		out.println("<tr>");
		out.println("<th>SRNO</th>");
		out.println("<th>Student NAME</th>");
		out.println("<th>Email</th>");
		out.println("<th>Password</th>");
		out.println("<th>Course</th>");
		out.println("<th>Contact</th>");
		out.println("<th>Subject Name</th>");
		out.println("<th>DELETE</th>");
		out.println("<th>UPDATE</th>");
		out.println("</tr>");

		AddStudentService addstudentservice = new AddStudentServiceimpl();

		Optional<List<AddStudentModel>> o = addstudentservice.getAllStudents();

		if (o.isPresent()) {

			List<AddStudentModel> list = o.get();

			int count = 0;

			for (AddStudentModel model : list) {

				count++;

				out.println("<tr>");

				out.println("<td>" + count + "</td>");
				out.println("<td>" + model.getStudent_name() + "</td>");
				out.println("<td>" + model.getEmail() + "</td>");
				out.println("<td>" + model.getPassword() + "</td>");
				out.println("<td>" + model.getCourse() + "</td>");
				out.println("<td>" + model.getContact() + "</td>");
				out.println("<td>" + model.getSubject_name() + "</td>");

				out.println("<td>");
				out.println("<a href='DeleteStudent?student_id="
						+ model.getStudent_id() + "'>DELETE</a>");
				out.println("</td>");

				out.println("<td>");

				out.println("<a href='UpdateStudent?"
						+ "student_id=" + model.getStudent_id()
						+ "&student_name=" + model.getStudent_name()
						+ "&email=" + model.getEmail()
						+ "&password=" + model.getPassword()
						+ "&course=" + model.getCourse()
						+ "&contact=" + model.getContact()
						+ "&subject_id=" + model.getSubject_id()
						+ "'>UPDATE</a>");

				out.println("</td>");

				out.println("</tr>");
			}

		} else {

			out.println("<tr>");
			out.println("<td colspan='8'>No Data Found in Student</td>");
			out.println("</tr>");
		}

		out.println("</table>");
		out.println("</div>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}