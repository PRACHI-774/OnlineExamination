package controller;

import java.util.Optional;
import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.*;
import model.ResultModel;
import service.ResultService;
import service.ResultServiceImpl;

@WebServlet("/ViewResult")
public class ViewResult extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		ResultService service = new ResultServiceImpl();

		Optional<List<ResultModel>> op = service.getAllResult();

		out.println("<html>");
		out.println("<head>");

		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

		out.println("</head>");

		out.println("<body>");

		out.println("<div class='container mt-5'>");

		out.println("<h2 class='text-center text-primary'>All Students Results</h2>");

		if(op.isPresent()) {

			List<ResultModel> list = op.get();

			out.println("<table class='table table-bordered table-striped mt-4'>");

			out.println("<tr>");
			out.println("<th>Result ID</th>");
			out.println("<th>Student Name</th>");
			out.println("<th>Exam Name</th>");
			out.println("<th>Subject Name</th>");
			out.println("<th>Total Marks</th>");
			out.println("<th>Obtained Marks</th>");
			out.println("<th>Percentage</th>");
			out.println("<th>Status</th>");
			out.println("</tr>");

			for(ResultModel r : list) {

				out.println("<tr>");

				out.println("<td>"+r.getResult_id()+"</td>");
				out.println("<td>"+r.getStudent_name()+"</td>");
				out.println("<td>"+r.getExam_name()+"</td>");
				out.println("<td>"+r.getSubject_name()+"</td>");

				out.println("<td>"+r.getTotalMarks()+"</td>");
				out.println("<td>"+r.getObtainedMarks()+"</td>");
				out.println("<td>"+String.format("%.2f", r.getPercentage())+"%</td>");
				out.println("<td>"+r.getStatus()+"</td>");

				out.println("</tr>");
			}

			out.println("</table>");
		}
		else {

			out.println("<h3 class='text-danger text-center'>No Results Found</h3>");
		}

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}
}
