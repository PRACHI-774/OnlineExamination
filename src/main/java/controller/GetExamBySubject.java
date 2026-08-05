package controller;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class GetExamBySubject
 */
@WebServlet("/GetExamBySubject")
public class GetExamBySubject extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int subject_id = Integer.parseInt(request.getParameter("subject_id"));

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexam",
                    "root",
                    "sanjana@2002"
            );

            PreparedStatement ps = con.prepareStatement(
                    "SELECT exam_id FROM subject_exam WHERE subject_id = ?"
            );

            ps.setInt(1, subject_id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int exam_id = rs.getInt("exam_id");

                HttpSession session = request.getSession();
                session.setAttribute("exam_id", exam_id);

                response.sendRedirect("StartTest");

            } else {
                response.getWriter().println("No exam assigned to this subject");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
