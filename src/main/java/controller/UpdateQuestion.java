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

@WebServlet("/UpdateQuestion")
public class UpdateQuestion extends HttpServlet {

	// FORM DISPLAY

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		RequestDispatcher r =
		request.getRequestDispatcher("NavBar.html");

		r.include(request, response);

		int question_id =
		Integer.parseInt(
		request.getParameter("question_id"));

		int exam_id =
		Integer.parseInt(
		request.getParameter("exam_id"));

		String question_text =
		request.getParameter("question_text");

		String option1 =
		request.getParameter("option1");

		String option2 =
		request.getParameter("option2");

		String option3 =
		request.getParameter("option3");

		String option4 =
		request.getParameter("option4");

		String correct_answer =
		request.getParameter("correct_answer");

		String exam_status =
		request.getParameter("exam_status");

		out.println("<div class='container mt-5 bg-dark p-5 w-50'>");

		out.println("<form action='UpdateQuestion' method='post'>");

		out.println("<input type='hidden' "
		+ "name='id' value='"
		+ question_id + "'/>");

		out.println("<input type='number' "
		+ "name='eid' value='"
		+ exam_id
		+ "' style='width:670px;"
		+ "height:40px;"
		+ "font-size:18px;'/>");

		out.println("<input type='text' "
		+ "name='question_text' value='"
		+ question_text
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='option1' value='"
		+ option1
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='option2' value='"
		+ option2
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='option3' value='"
		+ option3
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='option4' value='"
		+ option4
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='correct' value='"
		+ correct_answer
		+ "' class='form-control mt-3'/>");

		out.println("<input type='text' "
		+ "name='exam_status' value='"
		+ exam_status
		+ "' class='form-control mt-3'/>");

		out.println("<input type='submit' "
		+ "value='Update Question' "
		+ "class='btn btn-primary mt-3'/>");

		out.println("</form>");

		out.println("</div>");
	}

	// UPDATE LOGIC

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int Qid =
		Integer.parseInt(
		request.getParameter("id"));

		int Eid =
		Integer.parseInt(
		request.getParameter("eid"));

		String Qname =
		request.getParameter("question_text");

		String option1 =
		request.getParameter("option1");

		String option2 =
		request.getParameter("option2");

		String option3 =
		request.getParameter("option3");

		String option4 =
		request.getParameter("option4");

		String correctanswer =
		request.getParameter("correct");

		String exam_status =
		request.getParameter("exam_status");

		AddQuestionModel model =
		new AddQuestionModel();

		model.setQuestion_id(Qid);

		model.setExam_id(Eid);

		model.setQuestion_text(Qname);

		model.setOption1(option1);

		model.setOption2(option2);

		model.setOption3(option3);

		model.setOption4(option4);

		model.setCorrect_answer(correctanswer);

		model.setExam_status(exam_status);

		AddQuestionService service =
		new AddQuestionServiceImpl();

		boolean result =
		service.isUpdateQuestion(model);

		if(result)
		{
			response.sendRedirect("ViewQuestion");
		}
		else
		{
			response.getWriter().println(
			"<h3>Update Failed</h3>");
		}
	}
}