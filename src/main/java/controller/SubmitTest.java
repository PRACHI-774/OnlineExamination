package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.AddQuestionModel;
import service.AddQuestionService;
import service.AddQuestionServiceImpl;
import model.ResultModel;
import service.ResultService;
import service.ResultServiceImpl;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet("/SubmitTest")
public class SubmitTest extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession();

		AddQuestionService service = new AddQuestionServiceImpl();
		Optional<List<AddQuestionModel>> op = service.getAllQuestion();

		if (!op.isPresent()) {
			out.println("<h3>No Questions Found</h3>");
			return;
		}

		List<AddQuestionModel> list = op.get();

		int score = 0;

		// CALCULATE SCORE
		for (int i = 0; i < list.size(); i++) {

			AddQuestionModel q = list.get(i);

			String userAns = (String) session.getAttribute("ans_" + i);

			if (userAns != null && userAns.equals(q.getCorrect_answer())) {
				score++;
			}
		}

		int total = list.size();

		double percentage = ((double) score / total) * 100;

		String result;

		if (percentage >= 40) {
			result = "PASS";
		} else {
			result = "FAIL";
		}

		session.invalidate();

		// RESULT UI
		out.println("<html><head>");
		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
		out.println("</head><body>");

		out.println("<div class='container mt-5'>");
		out.println("<div class='card p-4 text-center'>");

		out.println("<h2 class='text-success'>Exam Result</h2>");
		out.println("<hr>");

		out.println("<h4>Obtained Marks: <b>" + score + "</b></h4>");
		out.println("<h4>Total Marks: <b>" + total + "</b></h4>");

		out.println("<h4>Percentage: <b>" + String.format("%.2f", percentage) + "%</b></h4>");

		if (result.equals("PASS")) {
			out.println("<h3 class='text-success'>Result Status: PASS</h3>");
		} else {
			out.println("<h3 class='text-danger'>Result Status: FAIL</h3>");
		}

		out.println("</div>");
		out.println("</div>");

		out.println("</body></html>");
	}
}
