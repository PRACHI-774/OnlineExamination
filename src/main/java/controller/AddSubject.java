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
import java.util.Optional;


@WebServlet("/AddSubject")
public class AddSubject extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		 RequestDispatcher r=request.getRequestDispatcher("NavBar.html");
		 r.include(request, response);
		

		out.println("<link rel='stylesheet' href='css/Subject.css'>");
		out.println("<form name='frm' action='' method='post>'");
	
		out.println("<div class='container Subject'>");
		out.println("<h5>Add Subject</h5>");
		out.println("<div class='form-group'>");
		
		
		out.println("<label>Subject Name</label>");
		out.println("<br/>");
		out.println("<input type='textarea' name='subject'>");
		out.println("<br/>");
		 
		out.println("<input  type='submit' name='s' value='Add New Subject' id='button'>");
		out.println("</input>");out.println("<br/>");
		out.println("</div>");
		out.println("</div>");
		out.println("</form>");
		
		String btnValue=request.getParameter("s");
		 if(!Optional.ofNullable(btnValue).isEmpty())
		   {
			 
			 String subject_name=request.getParameter("subject");
			 
			  
			   AddSubjectModel model=new AddSubjectModel();
			  
			  model.setSubject_name(subject_name);
			   AddSubjectService addsubjectservice= new  AddSubjectServiceImpl();
			   boolean result=addsubjectservice.isAddSubject(model);
			   if(result)
			   {
				   out.println("<h6>New Subject Added</h6>");
			   }
			   else
			   {
				   out.println("<h6>New  Subject not Added</h6>");
			   }
		   }
	}





	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}