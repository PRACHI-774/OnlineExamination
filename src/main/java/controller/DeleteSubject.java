package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.AddSubjectService;
import service.AddSubjectServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/DeleteSubject")
public class DeleteSubject extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		int subject_id=Integer.parseInt(request.getParameter("subject_id"));
		AddSubjectService addsubjectService=new AddSubjectServiceImpl();
		boolean result=addsubjectService.isDeleteSubject(subject_id);

         if(result)
         {
        	 response.sendRedirect("ViewSubject");
         }
		}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
