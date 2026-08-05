package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AddSubjectModel;
import service.AddSubjectService;
import service.AddSubjectServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UpdateSubject")
public class UpdateSubject extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter(); 
		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);
		int subject_id = Integer.parseInt(request.getParameter("subject_id"));
		String subject_name =request.getParameter("subject_name");
		
		
		out.println("<div class ='container mt-5 bg-dark p-5 w-50 '>");
		out.println("<form name ='frm' action='' method='post' >");

		out.println("<div class ='form-group mt-3 '>");
		out.println("<div> <input type ='hidden' name = 'id' value ='"+subject_id+"' placeholder ='Enter Subject id' class ='form-control' />");
		out.println("</div>");
		
		out.println("<div class ='form-group mt-3 '>");
		out.println("<div> <input type ='text' name = 'name' value ='"+subject_name+"' placeholder ='Enter Subject  Name' class ='form-control' />");
		out.println("</div>");

		out.println("<div class ='form-group mt-3'>");
		out.println("<div> <input type ='submit' name = 's' value ='Update Subject'  class ='form-control'  />");
		out.println("</div>");

		out.println("</form>");
		out.println("</div>");
		
		String button = request.getParameter("s");
		if(button != null) {
			int Sid = Integer.parseInt(request.getParameter("id")); 
			String Sname = request.getParameter("name");
			AddSubjectModel model = new AddSubjectModel();
			model.setSubject_id(Sid);
			model.setSubject_name(Sname);
			AddSubjectService addsubjectService = new AddSubjectServiceImpl();
			boolean result = addsubjectService.isUpdateSubject(model);
			if(result) {
				response.sendRedirect("ViewSubject");
			}
			else {
				out.println("<h5>Something erroe is there</h5>");
			}
		}
	
	}
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}