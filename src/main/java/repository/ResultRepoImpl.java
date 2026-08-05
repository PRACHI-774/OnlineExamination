package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.ResultModel;

public class ResultRepoImpl implements ResultRepo {

	Connection con;

	public ResultRepoImpl() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineexam", "root", "Prachi@12");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	@Override
	public boolean saveResult(ResultModel model) {

		try {

			PreparedStatement ps = con.prepareStatement(

					"INSERT INTO result(student_id, exam_id, total_marks, obtained_marks, percentage, status) VALUES (?,?,?,?,?,?)");

			ps.setInt(1, model.getStudent_id());
			ps.setInt(2, model.getExam_id());
			ps.setInt(3, model.getTotalMarks());
			ps.setInt(4, model.getObtainedMarks());
			ps.setDouble(5, model.getPercentage());
			ps.setString(6, model.getStatus());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<ResultModel> getAllResults() {

		List<ResultModel> list = new ArrayList<>();

		try {

			PreparedStatement ps = con.prepareStatement(

					"SELECT r.*, s.student_name, e.exam_name, " +
					"(SELECT subject_name FROM subject " +
					"WHERE subject.subject_id = s.subject_id) AS subject_name " +

					"FROM result r " +

					"JOIN student s " +
					"ON r.student_id = s.student_id " +

					"JOIN exam e " +
					"ON r.exam_id = e.exam_id"

			
			);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				ResultModel r = new ResultModel();

				r.setResult_id(rs.getInt("result_id"));

				r.setStudent_id(rs.getInt("student_id"));

				r.setExam_id(rs.getInt("exam_id"));


				r.setStudent_name(rs.getString("student_name"));

				r.setExam_name(rs.getString("exam_name"));

				r.setSubject_name(rs.getString("subject_name"));
				r.setTotalMarks(rs.getInt("total_marks"));

				r.setObtainedMarks(rs.getInt("obtained_marks"));

				r.setPercentage(rs.getDouble("percentage"));

				r.setStatus(rs.getString("status"));

				list.add(r);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return list;
	}
}