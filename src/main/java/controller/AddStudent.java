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
import model.AddStudentModel;
import service.AddStudentService;
import service.AddStudentServiceimpl;

@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");
		r.include(request, response);

		out.println("<link rel='stylesheet' href='css/AddStudent.css'>");
		out.println("<form name='frm' action='AddStudent' method='post'>");

		out.println("<div class='container student'>");
		out.println("<h3>Add Student</h3>");
		out.println("<div class='form-group'>");
		out.println("<label>Student Name</label>");
		
		out.println("<input type='text' name='sname'/>");
		

		out.println("<label>Email</label>");
	
		out.println("<input type='text' name='email'/>");
		

		out.println("<label>Password</label>");
	
		out.println("<input type='text' name='password'>");
	

		out.println("<label>Course</label>");
	
		out.println("<input type='text' name='course'>");
	   

	    out.println("<label>Contact</label>");

		out.println("<input type='text' name='contact'>");
	       
	    
	    out.println("<label>Subject</label>");
	   
	    out.println("<select name='subjectid' style='width:80%; height:40px; margin-left:60px; margin-top:5px; margin-bottom:20px;'>");

	    AddStudentService service = new AddStudentServiceimpl();

	    Optional<List<AddStudentModel>> list = service.getAllSubjects();

	    if(list.isPresent())
	    {
	    	for(AddStudentModel model : list.get())
	    	{
	    		out.println(
	    		"<option value='"+model.getSubject_id()+"'>"
	    		+ model.getSubject_name() +
	    		"</option>"
	    		);
	    	}
	    }

	    out.println("</select>");
	    out.println("<br/>");


	    out.println("<input type='submit' name='s' value='Add New Student' id='button'>");
		out.println("</input>");out.println("<br/>");
		out.println("</div>");
		out.println("</div>");
		out.println("</form>");
		String btnValue=request.getParameter("s");
		if(!Optional.ofNullable(btnValue).isEmpty())
		   {

			   String student_name=request.getParameter("sname");
			   String email=request.getParameter("email");
			   String password=request.getParameter("password");
			   String course=request.getParameter("course");
			   String contact=request.getParameter("contact");
			   int subject_id = Integer.parseInt(request.getParameter("subjectid"));
			   
			   AddStudentModel model=new AddStudentModel();
			   model.setStudent_name(student_name);
			   model.setEmail(email);
			   model.setPassword(password);
			   model.setCourse(course);
			   model.setContact(contact);
			   model.setSubject_id(subject_id);
			   AddStudentService addstudentservice=new AddStudentServiceimpl();
			   boolean result=addstudentservice.isAddStudent(model);
			   if(result)
			   {
				   out.println("<center><h5>New Student Added</h5></center>");
				   
			   }
			   else
			   {
				   out.println("<center><h5>New Student not Added</h5></center>");
			   }
		   }
		}



	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
