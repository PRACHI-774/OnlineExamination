// ViewResultAdmin.java

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewResultAdmin")
public class ViewResultAdmin extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		/* Navbar */

		RequestDispatcher r =
				request.getRequestDispatcher("NavBar.html");

		r.include(request, response);

		out.println("<html>");
		out.println("<head>");

		out.println("<style>");

		out.println("*{");
		out.println("margin:auto;");
		out.println("padding:0;");
		out.println("box-sizing:border-box;");
		out.println("font-family:Arial;");
		out.println("}");

		out.println("body{");
		out.println("background:#f4f4f4;");
		out.println("}");

		out.println(".result-container{");
		out.println("width:85%;");
		out.println("margin:auto;");
		out.println("margin-top:30px;");
		out.println("}");

		out.println("table{");
		out.println("width:80%;");
		out.println("border-collapse:collapse;");
		out.println("background:white;");
		out.println("box-shadow:0px 3px 10px rgba(0,0,0,0.2);");
		out.println("}");

		out.println("th{");
		out.println("background:#e0e0e0;");
		out.println("padding:10px;");
		out.println("text-align:left;");
		out.println("font-size:14px;");
		out.println("border:1px solid #ccc;");
		out.println("}");

		out.println("td{");
		out.println("padding:10px;");
		out.println("border:1px solid #ccc;");
		out.println("font-size:12px;");
		out.println("}");

		out.println("tr:hover{");
		out.println("background:#f9f9f9;");
		out.println("}");

		out.println(".pass{");
		out.println("color:green;");
		out.println("font-weight:bold;");
		out.println("}");

		out.println(".fail{");
		out.println("color:red;");
		out.println("font-weight:bold;");
		out.println("}");

		out.println("</style>");

		out.println("</head>");
		out.println("<body>");

		out.println("<div class='result-container'>");

		out.println("<table>");

		out.println("<tr>");

		out.println("<th>SRNO</th>");
		out.println("<th>Student NAME</th>");
		out.println("<th>Email</th>");
		out.println("<th>Exam Name</th>");
		out.println("<th>Total Marks</th>");
		out.println("<th>Obtained Marks</th>");
		out.println("<th>Percentage</th>");
		out.println("<th>Status</th>");

		out.println("</tr>");

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/onlineexam",
					"root",
					"Prachi@12");

			PreparedStatement pstmt = con.prepareStatement(

					"select "
					+ "student.student_id,"
					+ "student.student_name,"
					+ "student.email,"
					+ "exam.exam_name,"
					+ "result.total_marks,"
					+ "result.obtained_marks,"
					+ "result.percentage,"
					+ "result.status "

					+ "from result "

					+ "inner join student "
					+ "on result.student_id = student.student_id "

					+ "inner join exam "
					+ "on result.exam_id = exam.exam_id");

			ResultSet rs = pstmt.executeQuery();

			while(rs.next())
			{
				out.println("<tr>");

				out.println("<td>"
						+ rs.getInt(1)
						+ "</td>");

				out.println("<td>"
						+ rs.getString(2)
						+ "</td>");

				out.println("<td>"
						+ rs.getString(3)
						+ "</td>");

				out.println("<td>"
						+ rs.getString(4)
						+ "</td>");

				out.println("<td>"
						+ rs.getInt(5)
						+ "</td>");

				out.println("<td>"
						+ rs.getInt(6)
						+ "</td>");

				out.println("<td>"
						+ rs.getDouble(7)
						+ "%"
						+ "</td>");

				String status = rs.getString(8);

				if(status.equalsIgnoreCase("Pass"))
				{
					out.println("<td class='pass'>"
							+ status
							+ "</td>");
				}
				else
				{
					out.println("<td class='fail'>"
							+ status
							+ "</td>");
				}

				out.println("</tr>");
			}

			con.close();

		}
		catch(Exception e)
		{
			out.println("<h2 style='color:red;'>"
					+ e.getMessage()
					+ "</h2>");
		}

		out.println("</table>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}