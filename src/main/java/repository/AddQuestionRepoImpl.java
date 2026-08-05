// AddQuestionRepoImpl.java

package repository;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.AddQuestionModel;

public class AddQuestionRepoImpl extends DBconfig
implements AddQuestionRepo {

	List<AddQuestionModel> addquestionList;

	@Override
	public boolean isAddQuestion(AddQuestionModel model) {

		try {

			pstmt = con.prepareStatement(

			"insert into questions "
			+ "(exam_id,question_text,option1,"
			+ "option2,option3,option4,correct_answer) "
			+ "values(?,?,?,?,?,?,?)"

			);

			pstmt.setInt(1, model.getExam_id());
			pstmt.setString(2, model.getQuestion_text());
			pstmt.setString(3, model.getOption1());
			pstmt.setString(4, model.getOption2());
			pstmt.setString(5, model.getOption3());
			pstmt.setString(6, model.getOption4());
			pstmt.setString(7, model.getCorrect_answer());

			int value = pstmt.executeUpdate();

			return value > 0;

		}
		catch(Exception ex) {

			System.out.println("Insert Error = " + ex);

			return false;
		}
	}

	@Override
	public Optional<List<AddQuestionModel>>
	getAllQuestion() {

		try {

			addquestionList =
					new ArrayList<AddQuestionModel>();

			pstmt = con.prepareStatement(

					"select q.question_id,"
					+ "q.exam_id,"
					+ "q.question_text,"
					+ "q.option1,"
					+ "q.option2,"
					+ "q.option3,"
					+ "q.option4,"
					+ "q.correct_answer,"
					+ "e.exam_status "

					+ "from questions q "

					+ "left join exam e "

					+ "on q.exam_id=e.exam_id"

					);

			rs = pstmt.executeQuery();

			while(rs.next()) {

				AddQuestionModel model =
						new AddQuestionModel();

				model.setQuestion_id(rs.getInt(1));
				model.setExam_id(rs.getInt(2));
				model.setQuestion_text(rs.getString(3));

				model.setOption1(rs.getString(4));
				model.setOption2(rs.getString(5));
				model.setOption3(rs.getString(6));
				model.setOption4(rs.getString(7));

				model.setCorrect_answer(rs.getString(8));

				model.setExam_status(
						rs.getString(9));

				addquestionList.add(model);
			}

			return Optional.ofNullable(
					addquestionList);

		}
		catch(Exception ex) {

			System.out.println(
					"View Error = " + ex);

			return Optional.empty();
		}
	}

	@Override
	public boolean isDeleteQuestion(
			int question_id) {

		try {

			pstmt = con.prepareStatement(

			"delete from questions "
			+ "where question_id=?"

			);

			pstmt.setInt(1, question_id);

			return pstmt.executeUpdate() > 0;

		}
		catch(Exception ex) {

			System.out.println(
					"Delete Error = " + ex);

			return false;
		}
	}

	@Override
	public boolean isUpdateQuestion(
			AddQuestionModel model) {

		try {

			String sql =
					// UPDATE QUESTIONS TABLE

					

					"update questions set "

					+ "exam_id=?, "
					+ "question_text=?, "
					+ "option1=?, "
					+ "option2=?, "
					+ "option3=?, "
					+ "option4=?, "
					+ "correct_answer=? "

					+ "where question_id=?";

					pstmt = con.prepareStatement(sql);

					pstmt.setInt(1, model.getExam_id());
					pstmt.setString(2, model.getQuestion_text());
					pstmt.setString(3, model.getOption1());
					pstmt.setString(4, model.getOption2());
					pstmt.setString(5, model.getOption3());
					pstmt.setString(6, model.getOption4());
					pstmt.setString(7, model.getCorrect_answer());
					pstmt.setInt(8, model.getQuestion_id());

					int value1 = pstmt.executeUpdate();


					// UPDATE EXAM STATUS TABLE

					String sql2 =

					"update exam set exam_status=? "
					+ "where exam_id=?";

					pstmt = con.prepareStatement(sql2);

					pstmt.setString(1, model.getExam_status());

					pstmt.setInt(2, model.getExam_id());

					int value2 = pstmt.executeUpdate();

					return value1 > 0 || value2 > 0;
		}
		catch(Exception ex) {

			System.out.println(
					"Update Error = " + ex);

			return false;
		}
	}
	@Override
	public Optional<List<AddQuestionModel>> getQuestionsByExamId(int exam_id) {

	    List<AddQuestionModel> list = new ArrayList<>();

	    try {

	        pstmt = con.prepareStatement(

	            "select q.question_id,"
	            + "q.exam_id,"
	            + "q.question_text,"
	            + "q.option1,"
	            + "q.option2,"
	            + "q.option3,"
	            + "q.option4,"
	            + "q.correct_answer,"
	            + "e.exam_status "

	            + "from questions q "

	            + "left join exam e "

	            + "on q.exam_id=e.exam_id "

	            + "where q.exam_id=?"
	        );

	        pstmt.setInt(1, exam_id);

	        rs = pstmt.executeQuery();

	        while (rs.next()) {

	            AddQuestionModel model =
	                    new AddQuestionModel();

	            model.setQuestion_id(rs.getInt(1));
	            model.setExam_id(rs.getInt(2));
	            model.setQuestion_text(rs.getString(3));

	            model.setOption1(rs.getString(4));
	            model.setOption2(rs.getString(5));
	            model.setOption3(rs.getString(6));
	            model.setOption4(rs.getString(7));

	            model.setCorrect_answer(rs.getString(8));

	            model.setExam_status(rs.getString(9));

	            list.add(model);
	        }

	        return Optional.of(list);

	    }
	    catch(Exception ex) {

	        System.out.println(
	                "Question By Exam Error = " + ex);
	    }

	    return Optional.empty();
	}
}