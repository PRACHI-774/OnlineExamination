package controller;

import java.io.IOException;
import java.io.PrintWriter;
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
 * Servlet implementation class AddExam
 */
@WebServlet("/AddExam")
public class AddExam extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);
		
		out.println("<link rel='stylesheet' href='css/AddExam.css'>");
		out.println("<form name='frm' action='AddExam' method='post'>");
		

		out.println("<div class='container Exam'>");
		out.println("<h5>Add Exam</h5>");
		out.println("<div class='form-group'>");
		out.println("<label>Exam Name</label>");
		out.println("<br/>");
		out.println("<input type='text' name='ename'/>");
		out.println("<br/>");

		out.println("<label>Subject Id</label>");
		out.println("<br/>");
		out.println("<input type='number' name='subject_id'/>");
		out.println("<br/>");

		out.println("<label>Total Questions</label>");
		out.println("<br/>");
		out.println("<input type='number' name='total_questions'>");
		out.println("<br/>");

		out.println("<label>Total Marks</label>");
		out.println("<br/>");
		out.println("<input type='number' name='total_marks'>");
	    out.println("<br/>");

	    out.println("<label>Duration</label>");
		out.println("<br/>");
		out.println("<input type='number' name='duration'>");
	    out.println("<br/>");
	    
	    out.println("<label>Status</label>");
	  		out.println("<br/>");
	  		out.println("<input type='text' name='status'>");
	  	    out.println("<br/>");

		out.println("<input type='submit' name='s' value='Add New Exam' id='button'>");
		out.println("</input>");out.println("<br/>");
		out.println("</div>");
		out.println("</div>");
		
		out.println("</form>");
		String btnValue=request.getParameter("s");
		if(!Optional.ofNullable(btnValue).isEmpty())
		   {

			   String exam_name=request.getParameter("ename");
			   int subject_id = Integer.parseInt(request.getParameter("subject_id"));
			   int total_question=Integer.parseInt(request.getParameter("total_questions"));
			   int total_marks=Integer.parseInt(request.getParameter("total_marks"));
			   int duration=Integer.parseInt(request.getParameter("duration"));
			   String exam_status=request.getParameter("status");

			   AddExamModel model=new AddExamModel();
			   model.setExam_name(exam_name);
			   model.setSubject_id(subject_id);
			   model.setTotal_questions(total_question);
			   model.setTotal_marks(total_marks);
			   model.setExam_duration(duration);
			   model.setExam_status(exam_status);
			   AddExamService addexamservice=new AddExamServiceimpl();
			   boolean result=addexamservice.isAddExam(model);
			   if(result)
			   {
				   out.println("<center><h5'>New Exam Added</h5></center>");
			   }
			   else
			   {
				   out.println("<center><h5'>New Exam not Added</h5></center>");
			   }
		   }
		}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
