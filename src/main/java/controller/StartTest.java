package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.AddQuestionModel;
import model.AddExamModel;
import model.ResultModel;

import service.AddQuestionService;
import service.AddQuestionServiceImpl;
import service.AddExamService;
import service.AddExamServiceimpl;
import service.ResultService;
import service.ResultServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet("/StartTest")
public class StartTest extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession();

		// ================= GET EXAM ID =================

		String examParam = request.getParameter("exam_id");

		if (examParam != null) {

			session.setAttribute("exam_id", Integer.parseInt(examParam));
		}

		Integer exam_id = (Integer) session.getAttribute("exam_id");

		if (exam_id == null) {

			out.println("<h2 style='color:red;text-align:center;'>Exam Not Found</h2>");

			return;
		}

		// ================= GET EXAM =================

		AddExamService examService = new AddExamServiceimpl();

		Optional<List<AddExamModel>> examOp = examService.getAllExam();

		AddExamModel exam = examOp.get().stream()
				.filter(e -> e.getExam_id() == exam_id)
				.findFirst()
				.orElse(null);

		if (exam == null) {

			out.println("<h2 style='color:red;text-align:center;'>Exam Not Found</h2>");

			return;
		}

		// ================= EXAM STATUS =================

		if (!"STARTED".equalsIgnoreCase(
				exam.getExam_status() == null ? "" : exam.getExam_status().trim())) {

			out.println("<html><body>");

			out.println("<div class='container mt-5 text-center'>");

			out.println("<h2 class='text-danger'>Exam Not Started Yet</h2>");

			out.println("</div>");

			out.println("</body></html>");

			return;
		}

		// ================= QUESTIONS =================

		AddQuestionService service = new AddQuestionServiceImpl();

		Optional<List<AddQuestionModel>> op = service.getQuestionsByExamId(exam_id);

		if (!op.isPresent() || op.get().isEmpty()) {

			out.println("<h2>No Questions Found</h2>");

			return;
		}

		List<AddQuestionModel> list = op.get();

		// ================= QUESTION INDEX =================

		Integer index = (Integer) session.getAttribute("index");

		if (index == null) {

			index = 0;
		}

		String gotoQuestion = request.getParameter("goto");

		if (gotoQuestion != null) {

			index = Integer.parseInt(gotoQuestion);
		}

		// ================= SAVE ANSWER =================

		String answer = request.getParameter("answer");

		if (answer != null) {

			session.setAttribute("ans_" + index, answer);
		}

		// ================= ACTION =================

		String action = request.getParameter("action");

		if ("next".equals(action) && index < list.size() - 1) {

			index++;
		}

		if ("previous".equals(action) && index > 0) {

			index--;
		}

		// ================= SUBMIT =================

		if ("submit".equals(action)) {

			int score = 0;

			for (int i = 0; i < list.size(); i++) {

				String userAns = (String) session.getAttribute("ans_" + i);

				if (userAns != null &&
						userAns.equals(list.get(i).getCorrect_answer())) {

					score++;
				}
			}

			int total = list.size();

			double percentage = ((double) score / total) * 100;

			String status = (percentage >= 40) ? "PASS" : "FAIL";

			Integer student_id = (Integer) session.getAttribute("student_id");

			String student_name = (String) session.getAttribute("student_name");

			ResultModel rm = new ResultModel();

			rm.setStudent_id(student_id);
			rm.setExam_id(exam_id);
			rm.setTotalMarks(total);
			rm.setObtainedMarks(score);
			rm.setPercentage(percentage);
			rm.setStatus(status);

			ResultService rs = new ResultServiceImpl();

			rs.saveResult(rm);

			// ================= REMOVE ONLY EXAM DATA =================

			session.removeAttribute("timeLeft");

			session.removeAttribute("index");

			for (int i = 0; i < list.size(); i++) {

				session.removeAttribute("ans_" + i);
			}

			// ================= RESULT PAGE =================

			out.println("<html>");

			out.println("<head>");

			out.println(
					"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

			out.println("</head>");

			out.println("<body class='bg-light'>");

			out.println("<div class='container mt-5'>");

			out.println("<div class='card shadow p-5 text-center'>");

			out.println("<h2 class='text-success'>Exam Result</h2>");

			out.println("<hr>");

			out.println("<h4>Student Name : " + student_name + "</h4>");

			out.println("<h4>Student ID : " + student_id + "</h4>");

			out.println("<h4>Exam ID : " + exam_id + "</h4>");

			out.println("<h4>Obtained Marks : " + score + "</h4>");

			out.println("<h4>Total Marks : " + total + "</h4>");

			out.println("<h4>Percentage : "
					+ String.format("%.2f", percentage)
					+ "%</h4>");

			if (status.equals("PASS")) {

				out.println("<h3 class='text-success'>Status : PASS</h3>");

			} else {

				out.println("<h3 class='text-danger'>Status : FAIL</h3>");
			}

			// ================= SMALL BACK BUTTON =================

			out.println("<a href='StudentHome' class='btn btn-success btn-sm mt-3'>Back</a>");

			out.println("</div>");

			out.println("</div>");

			out.println("</body>");

			out.println("</html>");

			return;
		}

		// ================= SAVE INDEX =================

		session.setAttribute("index", index);

		AddQuestionModel model = list.get(index);

		// ================= HTML =================

		out.println("<html>");

		out.println("<head>");

		out.println(
				"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

		// ================= TIMER =================

		Integer timeLeft = (Integer) session.getAttribute("timeLeft");

		if (timeLeft == null) {

			timeLeft = exam.getExam_duration() * 60;

			session.setAttribute("timeLeft", timeLeft);
		}

		out.println("<script>");

		out.println("var time=" + timeLeft + ";");

		out.println("var x=setInterval(function(){");

		out.println("var m=Math.floor(time/60);");

		out.println("var s=time%60;");

		out.println("if(s<10){s='0'+s;}");

		out.println("document.getElementById('timer').innerHTML=m+':'+s;");

		out.println("time--;");

		out.println("fetch('SaveTimer?time='+time);");

		out.println("if(time<0){");

		out.println("clearInterval(x);");

		out.println("alert('Time Over');");

		out.println("window.location.href='StartTest?action=submit';");

		out.println("}");

		out.println("},1000);");

		out.println("</script>");

		out.println("</head>");

		out.println("<body class='bg-light'>");

		out.println("<div class='container mt-3'>");

		out.println("<h4 class='text-danger fw-bold'>⏳ Time Left : "
				+ "<span id='timer'></span></h4>");

		out.println("<div class='row'>");

		// ================= QUESTION =================

		out.println("<div class='col-md-8'>");

		out.println("<div class='card p-4'>");

		out.println("<h4>Question " + (index + 1)
				+ " / " + list.size() + "</h4>");

		out.println("<h5>" + model.getQuestion_text() + "</h5>");

		out.println("<form action='StartTest' method='get'>");

		out.println("<input type='radio' name='answer' value='"
				+ model.getOption1() + "'> "
				+ model.getOption1() + "<br><br>");

		out.println("<input type='radio' name='answer' value='"
				+ model.getOption2() + "'> "
				+ model.getOption2() + "<br><br>");

		out.println("<input type='radio' name='answer' value='"
				+ model.getOption3() + "'> "
				+ model.getOption3() + "<br><br>");

		out.println("<input type='radio' name='answer' value='"
				+ model.getOption4() + "'> "
				+ model.getOption4() + "<br><br>");

		if (index > 0) {

			out.println("<button name='action' value='previous' "
					+ "class='btn btn-secondary'>Previous</button>");
		}

		if (index < list.size() - 1) {

			out.println("<button name='action' value='next' "
					+ "class='btn btn-primary ms-2'>Next</button>");
		}

		if (index == list.size() - 1) {

			out.println("<button name='action' value='submit' "
					+ "class='btn btn-success ms-2'>Submit</button>");
		}

		out.println("</form>");

		out.println("</div>");

		out.println("</div>");

		// ================= PALETTE =================

		out.println("<div class='col-md-4'>");

		out.println("<div class='card p-3'>");

		for (int i = 0; i < list.size(); i++) {

			String color = (session.getAttribute("ans_" + i) != null)
					? "btn-success"
					: "btn-secondary";

			out.println("<a class='btn " + color
					+ " m-1' href='StartTest?goto="
					+ i + "'>" + (i + 1) + "</a>");
		}

		out.println("</div>");

		out.println("</div>");

		out.println("</div>");

		out.println("</div>");

		out.println("</body>");

		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}