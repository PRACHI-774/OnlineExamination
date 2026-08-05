package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/AssignSubjectExam")
public class AssignSubjectExam extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexam",
                    "root",
                    "Prachi@12"
            );

            String subject_id = request.getParameter("subject_id");
            String exam_id = request.getParameter("exam_id");

            // ================= SHOW FORM =================
            if (subject_id == null || exam_id == null) {

                out.println("<html><head><title>Assign Exam</title></head>");
                out.println("<body style='background:#f2f2f2;font-family:Arial;'>");

                out.println("<div style='width:40%;margin:auto;margin-top:80px;background:white;padding:20px;border-radius:10px;'>");

                out.println("<h2 style='text-align:center;'>Assign Exam to Subject</h2>");

                out.println("<form method='get' action='AssignSubjectExam'>");

                // ================= SUBJECT DROPDOWN =================
                out.println("Select Subject<br>");
                out.println("<select name='subject_id' style='width:100%;height:40px;'>");

                Statement st1 = con.createStatement();
                ResultSet rs1 = st1.executeQuery("SELECT * FROM subject");

                while (rs1.next()) {
                    out.println("<option value='" + rs1.getInt("subject_id") + "'>"
                            + rs1.getString("subject_name") + "</option>");
                }

                out.println("</select><br><br>");

                // ================= EXAM DROPDOWN =================
                out.println("Select Exam<br>");
                out.println("<select name='exam_id' style='width:100%;height:40px;'>");

                Statement st2 = con.createStatement();
                ResultSet rs2 = st2.executeQuery("SELECT * FROM exam");

                while (rs2.next()) {
                    out.println("<option value='" + rs2.getInt("exam_id") + "'>"
                            + rs2.getString("exam_name") + "</option>");
                }

                out.println("</select><br><br>");

                out.println("<button type='submit' style='width:100%;height:40px;background:#0d8bf2;color:white;'>Assign</button>");

                out.println("</form>");
                out.println("</div>");
                out.println("</body></html>");

                return;
            }

            // ================= INSERT =================
            int sid = Integer.parseInt(subject_id);
            int eid = Integer.parseInt(exam_id);

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO subject_exam(subject_id, exam_id) VALUES(?,?)"
            );

            ps.setInt(1, sid);
            ps.setInt(2, eid);

            int i = ps.executeUpdate();

            // ================= RESPONSE =================
            out.println("<html><body style='text-align:center;margin-top:100px;'>");

            if (i > 0) {
                out.println("<h2 style='color:green;'>✔ Exam Assigned Successfully</h2>");

                out.println("<br><a href='AssignSubjectExam'>Assign Another</a>");
                out.println("<br><br><a href='NavBar.html'>Go to Dashboard</a>");

            } else {
                out.println("<h2 style='color:red;'>Assignment Failed</h2>");
            }

            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>" + e.getMessage() + "</h3>");
        } finally {
            try {
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}