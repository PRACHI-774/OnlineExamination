package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.AddQuestionServiceImpl;
import service.AddQuestionService;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/DeleteQuestion")
public class DeleteQuestion extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		int question_id=Integer.parseInt(request.getParameter("question_id"));
		AddQuestionService addquestionService=new AddQuestionServiceImpl();
		boolean result=addquestionService.isDeleteQuestion(question_id);

         if(result)
         {
        	 response.sendRedirect("ViewQuestion");
         }
		}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
