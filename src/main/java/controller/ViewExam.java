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
import model.AddExamModel;
import service.AddExamService;
import service.AddExamServiceimpl;

/**
 * Servlet implementation class ViewExam
 */
@WebServlet("/ViewExam")
public class ViewExam extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
		 PrintWriter out=response.getWriter();
		 RequestDispatcher r=request.getRequestDispatcher("NavBar.html");
		 r.include(request, response);

		 out.println("<br/>");
		 out.println("<div class='container'>");
		 out.println("<table class='table table-striped table-bordered'>");
		 out.println("<tr>");
		 out.println("<th>SRNO</th>");
		 out.println("<th>Exam NAME</th>");
		 out.println("<th>Subject Id</th>");
		 out.println("<th>Total Question</th>");
		 out.println("<th>Total Marks</th>");
		 out.println("<th>Exam Duration</th>");
		 out.println("<th>Exam Status</th>");
		 out.println("<th>DELETE</th>");
		 out.println("<th>Update</th>");
		 out.println("</tr>");

         AddExamService addexamservice =new AddExamServiceimpl();
		 Optional<List<AddExamModel>> o=addexamservice.getAllExam();


		 if(o.isPresent())
		 {

			 List<AddExamModel> list=o.get();
			 int count=0;
			 for(AddExamModel model:list) {
				 ++count;
				 out.println("<tr>");
				 out.println("<td>"+count+"</td>");
				 out.println("<td>"+model.getExam_name()+"</td>");
				 out.println("<td>"+model.getSubject_id()+"</td>");
				 out.println("<td>"+model.getTotal_questions()+"</td>");
				 out.println("<td>"+model.getTotal_marks()+"</td>");
				 out.println("<td>"+model.getExam_duration()+"</td>");
				 out.println("<td>"+model.getExam_status()+"</td>");
				 out.println("<td><a href='DeleteExam?exam_id="+model.getExam_id()+"'>DELETE</a></td>");
				 out.println("<td><a href='UpdateExam?exam_id="+model.getExam_id()
				 +"&exam_name="+model.getExam_name()
				 +"&subject_id="+model.getSubject_id()
				 +"&total_questions="+model.getTotal_questions()
				 +"&total_marks="+model.getTotal_marks()
				 +"&exam_duration="+model.getExam_duration()
				 +"&exam_status="+model.getExam_status()+"'>UPDATE</a></td>");
			 }
		 }

		 else {
			 out.println("<tr><td colspan='5'>No Data Found in Exam</td></tr>");
			 }
		 out.println("</table>");
		 out.println("</div>");

		 }
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
