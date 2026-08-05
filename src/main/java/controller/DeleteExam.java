package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.AddExamService;
import service.AddExamServiceimpl;


@WebServlet("/DeleteExam")
public class DeleteExam extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		int exam_id=Integer.parseInt(request.getParameter("exam_id"));
		AddExamService addexamservice=new AddExamServiceimpl();
		boolean result=addexamservice.isDeleteExam(exam_id);

         if(result)
         {
        	 response.sendRedirect("ViewExam");
         }
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
