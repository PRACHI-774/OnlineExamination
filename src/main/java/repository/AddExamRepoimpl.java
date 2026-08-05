package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.AddExamModel;

public class AddExamRepoimpl extends DBconfig implements AddExamRepo {

	List<AddExamModel> addexamlist;

	@Override
	public boolean isAddExam(AddExamModel model) {

		try {

			pstmt = super.con.prepareStatement(
					"insert into exam values('0',?,?,?,?,?,?)");

			pstmt.setString(1, model.getExam_name());
			pstmt.setInt(2, model.getSubject_id());
			pstmt.setInt(3, model.getTotal_questions());
			pstmt.setInt(4, model.getTotal_marks());
			pstmt.setInt(5, model.getExam_duration());
			pstmt.setString(6, model.getExam_status());

			int value = pstmt.executeUpdate();

			return value > 0 ? true : false;

		} catch (Exception ex) {

			System.out.println("Error " + ex);
			return false;
		}
	}

	@Override
	public Optional<List<AddExamModel>> getAllExam() {

		try {

			addexamlist = new ArrayList<>();

			pstmt = super.con.prepareStatement("select * from exam");

			rs = pstmt.executeQuery();

			while (rs.next()) {

				AddExamModel model = new AddExamModel();

				model.setExam_id(rs.getInt(1));
				model.setExam_name(rs.getString(2));
				model.setSubject_id(rs.getInt(3));
				model.setTotal_questions(rs.getInt(4));
				model.setTotal_marks(rs.getInt(5));
				model.setExam_duration(rs.getInt(6));
				model.setExam_status(rs.getString(7));

				addexamlist.add(model);
			}

			return Optional.of(addexamlist);

		} catch (Exception ex) {

			System.out.println("Error " + ex);
		}

		return Optional.empty();
	}



	@Override
	public Optional<List<AddExamModel>> getAssignedExams(int subject_id) {

		List<AddExamModel> list = new ArrayList<>();

		try {

			String sql =
					"SELECT e.* FROM exam e " +
					"INNER JOIN subject_exam se " +
					"ON e.exam_id = se.exam_id " +
					"WHERE se.subject_id=?";

			pstmt = con.prepareStatement(sql);

			pstmt.setInt(1, subject_id);

			rs = pstmt.executeQuery();

			while (rs.next()) {

				AddExamModel model = new AddExamModel();

				model.setExam_id(rs.getInt(1));
				model.setExam_name(rs.getString(2));
				model.setSubject_id(rs.getInt(3));
				model.setTotal_questions(rs.getInt(4));
				model.setTotal_marks(rs.getInt(5));
				model.setExam_duration(rs.getInt(6));
				model.setExam_status(rs.getString(7));

				list.add(model);
			}

			return Optional.of(list);

		} catch (Exception ex) {

			System.out.println("Assigned Exam Error " + ex);
		}

		return Optional.empty();
	}

	@Override
	public boolean isDeleteExam(int exam_id) {

		try {

			pstmt = con.prepareStatement(
					"delete from exam where exam_id=?");

			pstmt.setInt(1, exam_id);

			return pstmt.executeUpdate() > 0 ? true : false;

		} catch (Exception ex) {

			return false;
		}
	}

	@Override
	public boolean isUpdateExam(AddExamModel model) {

		try {

			pstmt = con.prepareStatement(
					"update exam set exam_name=?, subject_id=?, total_questions=?, total_marks=?, exam_duration=?, exam_status=? where exam_id=?");

			pstmt.setString(1, model.getExam_name());
			pstmt.setInt(2, model.getSubject_id());
			pstmt.setInt(3, model.getTotal_questions());
			pstmt.setInt(4, model.getTotal_marks());
			pstmt.setInt(5, model.getExam_duration());
			pstmt.setString(6, model.getExam_status());
			pstmt.setInt(7, model.getExam_id());

			int value = pstmt.executeUpdate();

			if (value > 0) {

				return true;

			} else {

				return false;
			}

		} catch (Exception ex) {

			System.out.println("Error is " + ex);
			return false;
		}
		
	}
}