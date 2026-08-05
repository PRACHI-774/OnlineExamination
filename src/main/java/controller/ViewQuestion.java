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
import java.net.URLEncoder;
import java.util.List;
import java.util.Optional;

@WebServlet("/ViewQuestion")
public class ViewQuestion extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		RequestDispatcher r = request.getRequestDispatcher("NavBar.html");

		r.include(request, response);

		out.println("<br/>");

		out.println("<div class='container'>");

		out.println("<table class='table table-striped table-bordered'>");

		out.println("<tr>");

		out.println("<th>SRNO</th>");
		out.println("<th>EXAM ID</th>");
		out.println("<th>QUESTION</th>");
		out.println("<th>OPTION 1</th>");
		out.println("<th>OPTION 2</th>");
		out.println("<th>OPTION 3</th>");
		out.println("<th>OPTION 4</th>");
		out.println("<th>CORRECT ANSWER</th>");
		out.println("<th>EXAM STATUS</th>");
		out.println("<th>DELETE</th>");
		out.println("<th>UPDATE</th>");

		out.println("</tr>");

		AddQuestionService service = new AddQuestionServiceImpl();

		Optional<List<AddQuestionModel>> o = service.getAllQuestion();

		if (o.isPresent()) {
			List<AddQuestionModel> list = o.get();

			int count = 0;

			for (AddQuestionModel model : list) {
				count++;

				String question = URLEncoder.encode(model.getQuestion_text(), "UTF-8");

				String op1 = URLEncoder.encode(model.getOption1(), "UTF-8");

				String op2 = URLEncoder.encode(model.getOption2(), "UTF-8");

				String op3 = URLEncoder.encode(model.getOption3(), "UTF-8");

				String op4 = URLEncoder.encode(model.getOption4(), "UTF-8");

				String ans = URLEncoder.encode(model.getCorrect_answer(), "UTF-8");

				String exam_status = URLEncoder.encode(model.getExam_status(), "UTF-8");

				out.println("<tr>");

				out.println("<td>" + count + "</td>");

				out.println("<td>" + model.getExam_id() + "</td>");

				out.println("<td>" + model.getQuestion_text() + "</td>");

				out.println("<td>" + model.getOption1() + "</td>");

				out.println("<td>" + model.getOption2() + "</td>");

				out.println("<td>" + model.getOption3() + "</td>");

				out.println("<td>" + model.getOption4() + "</td>");

				out.println("<td>" + model.getCorrect_answer() + "</td>");

				if (model.getExam_status().equalsIgnoreCase("STARTED")) {
					out.println("<td style='color:green;font-weight:bold;'>" + model.getExam_status() + "</td>");
				} else {
					out.println("<td style='color:red;font-weight:bold;'>" + model.getExam_status() + "</td>");
				}

				out.println("<td>");

				out.println("<a href='DeleteQuestion?question_id=" + model.getQuestion_id() + "'>DELETE</a>");

				out.println("</td>");

				out.println("<td>");

				out.println("<a href='UpdateQuestion?"

						+ "question_id=" + model.getQuestion_id()

						+ "&exam_id=" + model.getExam_id()

						+ "&question_text=" + question

						+ "&option1=" + op1

						+ "&option2=" + op2

						+ "&option3=" + op3

						+ "&option4=" + op4

						+ "&correct_answer=" + ans

						+ "&exam_status=" + exam_status + "'>UPDATE</a>");

				out.println("</td>");

				out.println("</tr>");
			}
		} else {
			out.println("<tr><td colspan='11'>" + "No Questions Found" + "</td></tr>");
		}

		out.println("</table>");

		out.println("</div>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}