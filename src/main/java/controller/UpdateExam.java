package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.AddExamModel;

import service.AddExamService;
import service.AddExamServiceimpl;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UpdateExam")
public class UpdateExam extends HttpServlet {

	// SHOW FORM
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		RequestDispatcher r =
		request.getRequestDispatcher("NavBar.html");

		r.include(request, response);

		int examid =
		Integer.parseInt(request.getParameter("exam_id"));

		String examname =
		request.getParameter("exam_name");

		int subjectid =
		Integer.parseInt(request.getParameter("subject_id"));

		int totalquestions =
		Integer.parseInt(request.getParameter("total_questions"));

		int totalmarks =
		Integer.parseInt(request.getParameter("total_marks"));

		int examduration =
		Integer.parseInt(request.getParameter("exam_duration"));
		
		String examstatus =
				request.getParameter("exam_status");

		out.println("<div class='container mt-5 bg-dark p-5 w-50'>");

		out.println("<form action='UpdateExam' method='post'>");

		out.println("<input type='hidden' name='eid' value='"+examid+"'/>");

		out.println("<input type='text' name='ename' value='"+examname+"' class='form-control mt-3'/>");

		out.println("<input type='text' name='subid' value='"+subjectid+"' class='form-control mt-3'/>");

		out.println("<input type='text' name='totalque' value='"+totalquestions+"' class='form-control mt-3'/>");

		out.println("<input type='text' name='totalmarks' value='"+totalmarks+"' class='form-control mt-3'/>");

		out.println("<input type='text' name='eduration' value='"+examduration+"' class='form-control mt-3'/>");
		
		out.println("<input type='text' name='estatus' value='"+examstatus+"' class='form-control mt-3'/>");

		out.println("<input type='submit' value='Update Exam' class='form-control mt-3 btn btn-primary'/>");

		out.println("</form>");

		out.println("</div>");
		int exam_id =
				Integer.parseInt(request.getParameter("eid"));

				String exam_name =
				request.getParameter("ename");

				int subject_id =
				Integer.parseInt(request.getParameter("subid"));

				int total_questions =
				Integer.parseInt(request.getParameter("totalque"));

				int total_marks =
				Integer.parseInt(request.getParameter("totalmarks"));

				int exam_duration =
				Integer.parseInt(request.getParameter("eduration"));
				
				String exam_status =
						request.getParameter("estatus");

				AddExamModel model =
				new AddExamModel();

				model.setExam_id(exam_id);

				model.setExam_name(exam_name);

				model.setSubject_id(subject_id);

				model.setTotal_questions(total_questions);

				model.setTotal_marks(total_marks);

				model.setExam_duration(exam_duration);
				
				model.setExam_status(exam_status);

				AddExamService addExamService =
				new AddExamServiceimpl();

				boolean result =
				addExamService.isUpdateExam(model);

				if(result)
				{
					response.sendRedirect("ViewExam");
				}
				else
				{
					out.println("<h3>Update Failed</h3>");
				}
			}
	

	// UPDATE EXAM
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();

		int exam_id =
		Integer.parseInt(request.getParameter("eid"));

		String exam_name =
		request.getParameter("ename");

		int subject_id =
		Integer.parseInt(request.getParameter("subid"));

		int total_questions =
		Integer.parseInt(request.getParameter("totalque"));

		int total_marks =
		Integer.parseInt(request.getParameter("totalmarks"));

		int exam_duration =
		Integer.parseInt(request.getParameter("eduration"));

		String exam_status =
		request.getParameter("estatus");

		AddExamModel model =
		new AddExamModel();

		model.setExam_id(exam_id);

		model.setExam_name(exam_name);

		model.setSubject_id(subject_id);

		model.setTotal_questions(total_questions);

		model.setTotal_marks(total_marks);

		model.setExam_duration(exam_duration);
		
		model.setExam_status(exam_status);

		AddExamService addExamService =
		new AddExamServiceimpl();

		boolean result =
		addExamService.isUpdateExam(model);

		if(result)
		{
			response.sendRedirect("ViewExam");
		}
		else
		{
			out.println("<h3>Update Failed</h3>");
		}
	}
}