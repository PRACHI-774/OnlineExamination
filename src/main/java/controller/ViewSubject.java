package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.AddSubjectService;
import model.AddSubjectModel;
import service.AddSubjectServiceImpl;

import java.util.List;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.Optional;
@WebServlet("/ViewSubject")
public class ViewSubject extends HttpServlet {
	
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
			 out.println("<th>SUBJECT NAME</th>");
			 out.println("<th>DELETE</th>");
			 out.println("<th>UPDATE</th>");
			 out.println("</tr>");
			
             AddSubjectService addsubjectservice =new AddSubjectServiceImpl();			 
			 Optional<List<AddSubjectModel>> o=addsubjectservice.getAllSubject();
			
			 if(o.isPresent())
			 {
				 
				 List<AddSubjectModel> list=o.get();
				 int count=0;
				 for(AddSubjectModel model:list) {
					 ++count;
					 out.println("<tr>");
					 out.println("<td>"+count+"</td>");
					 out.println("<td>"+model.getSubject_name()+"</td>");

					 out.println("<td><a href='DeleteSubject?subject_id="
							 + model.getSubject_id()
							 + "'>DELETE</a></td>");
					 
					 out.println("<td><a href='UpdateSubject?subject_id="
							 + model.getSubject_id()
							 +"&subject_name="+model.getSubject_name()

							 + "'>UPDATE</a></td>");						
					 out.println("</tr>");

					
				 }
				 }
			 else {
				 out.println("<tr><td colspan='5'>No Data Found in Subject</td></tr>");		
				 }
			 out.println("</table>");
			 out.println("</div>");

			 }
       
    
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}