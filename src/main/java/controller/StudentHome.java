package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.AddExamModel;
import service.AddExamService;
import service.AddExamServiceimpl;

@WebServlet("/StudentHome")
public class StudentHome extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        Integer subject_id =
                (Integer) session.getAttribute(
                        "subject_id");

        if (subject_id == null) {

            out.println(
            "<h3 style='color:red;text-align:center;'>"
            + "Please Select Subject First"
            + "</h3>");

            return;
        }

        AddExamService service =
                new AddExamServiceimpl();

        Optional<List<AddExamModel>> op =
                service.getAssignedExams(subject_id);

        // ================= HTML START =================

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<title>Student Dashboard</title>");

        out.println(
        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println(
        "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css'>");

        // ================= CSS =================

        out.println("<style>");

        out.println(
        "body {"
        + "background: linear-gradient(rgba(0,0,0,0.6),rgba(0,0,0,0.6)),"
        + "url('https://images.unsplash.com/photo-1523240795612-9a054b0db644') "
        + "no-repeat center center/cover;"
        + "min-height:100vh;"
        + "color:white;"
        + "font-family:Arial;"
        + "}");

        out.println(
        ".navbar{"
        + "background:rgba(0,0,0,0.8)!important;"
        + "}");

        out.println(
        ".card{"
        + "border:none;"
        + "border-radius:20px;"
        + "transition:0.4s;"
        + "background:rgba(255,255,255,0.1);"
        + "backdrop-filter:blur(10px);"
        + "color:white;"
        + "}");

        out.println(
        ".card:hover{"
        + "transform:translateY(-10px);"
        + "box-shadow:0 10px 25px rgba(0,0,0,0.5);"
        + "}");

        out.println(
        ".card-body{"
        + "height:220px;"
        + "display:flex;"
        + "flex-direction:column;"
        + "justify-content:center;"
        + "align-items:center;"
        + "text-align:center;"
        + "}");

        out.println(
        "i{"
        + "font-size:50px;"
        + "margin-bottom:15px;"
        + "color:#00d4ff;"
        + "}");

        out.println(
        "a{"
        + "text-decoration:none;"
        + "color:white;"
        + "}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        // ================= NAVBAR =================

        out.println("<nav class='navbar navbar-dark'>");

        out.println("<div class='container-fluid'>");

        out.println(
        "<a class='navbar-brand'>🎓 Online Exam</a>");

        // RIGHT SIDE BUTTONS
        out.println("<div class='d-flex gap-2'>");

        out.println(
        "<a href='ProfileSTD' class='btn btn-danger'>"
        + "Profile"
        + "</a>");

        out.println(
        "<a href='logout' class='btn btn-danger'>"
        + "Logout"
        + "</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("</nav>");

        // ================= TITLE =================

        out.println(
        "<div class='container mt-5 text-center'>");

        out.println("<h2>Student Dashboard</h2>");

        out.println(
        "<div class='row g-4 justify-content-center mt-4'>");

        // ================= EXAMS =================

        if (op.isPresent()) {

            List<AddExamModel> list = op.get();

            for (AddExamModel e : list) {

                out.println("<div class='col-md-4'>");

                out.println("<div class='card shadow'>");

                out.println("<div class='card-body'>");

                out.println(
                "<i class='fa-solid fa-pencil'></i>");

                out.println(
                "<h4>"
                + e.getExam_name()
                + "</h4>");

                out.println(
                "<p>Total Marks : "
                + e.getTotal_marks()
                + "</p>");

                out.println(
                "<p>Duration : "
                + e.getExam_duration()
                + " min</p>");

                out.println(
                "<a href='StartTest?exam_id="
                + e.getExam_id()
                + "' class='btn btn-primary mt-2'>"
                + "Start Exam"
                + "</a>");

                out.println("</div>");

                out.println("</div>");

                out.println("</div>");
            }

        } else {

            out.println(
            "<h4 style='color:red;'>"
            + "No Exams Assigned"
            + "</h4>");
        }

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }
}