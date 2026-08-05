package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AddQuestionModel;
import service.AddQuestionService;
import service.AddQuestionServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

/**
 * Servlet implementation class AddQuestion
 */
@WebServlet("/AddQuestion")
public class AddQuestion extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);
		
		
		
		out.println("<link rel='stylesheet' href='css/AddQuestion.css'>");
		out.println("<form name='frm' action='AddQuestion' method='post'>");	
		out.println("<div class='container Question'>");
		out.println("<h5>Add Questions</h3>");
		out.println("<div class='form-group'>");
		
		out.println("<label>Exam Id</label>");
		out.println("<br/>");
		out.println("<input type='number' name='exam_id'/>");
		out.println("<br/>");
		
		out.println("<label>Question</label>");
		out.println("<br/>");
		out.println("<input type='textarea' name='question'>");
		out.println("<br/>");
		
		out.println("<label>Option 1</label>");
		out.println("<br/>");
		out.println("<input type='text' name='option1'>");
	    out.println("<br/>");
	    
		out.println("<label>Option 2</label>");
		out.println("<br/>");
		out.println("<input type='text' name='option2'>");
	    out.println("<br/>");
	    
		out.println("<label>Option 3</label>");
		out.println("<br/>");
		out.println("<input type='text' name='option3'>");
	    out.println("<br/>");
	    
		out.println("<label>Option 4</label>");
		out.println("<br/>");
		out.println("<input type='text' name='option4'>");
	    out.println("<br/>");
	    
		out.println("<label>Correct Answer</label>");
		out.println("<br/>");
		out.println("<input type='text' name='ans'>");
	    out.println("<br/>");
	    
	    out.println("<label>Exam Status</label>");
		out.println("<br/>");
		out.println("<input type='text' name='exam_status'>");
	    out.println("<br/>");
	    
		out.println("<input type='submit' name='s' value='Add New Question' id='button'>");
		out.println("</input>");out.println("<br/>");
		out.println("</div>");
		out.println("</div>");
		out.println("</form>");
		String btnValue=request.getParameter("s");
		 if(!Optional.ofNullable(btnValue).isEmpty())
		   {
			 int exam_id=Integer.parseInt(request.getParameter("exam_id"));
			 String question_text=request.getParameter("question");
			 String option1 =request.getParameter("option1");
			 String option2 =request.getParameter("option2");
			 String option3 =request.getParameter("option3");
			 String option4 =request.getParameter("option4");
			 String correct_answer=request.getParameter("ans");
			 String exam_status=request.getParameter("exam_status");
			 
			
			   AddQuestionModel model=new AddQuestionModel();
			  
			   model.setExam_id(exam_id);
			   model.setQuestion_text(question_text);
			   model.setOption1(option1);
			   model.setOption2(option2);
			   model.setOption3(option3);
			   model.setOption4(option4);
			   model.setCorrect_answer(correct_answer);
			   model.setExam_status(exam_status);
			   AddQuestionService addquestionservice= new  AddQuestionServiceImpl();
			   boolean result=addquestionservice.isAddQuestion(model);
			   if(result)
			   {
				   out.println("<center><h5>New Question Added</h5></center>");
			   }
			   else
			   {
				   out.println("<center><h5>New  Question not Added</h5></center>");
			   }
		   }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}