package service;
import repository.AddQuestionRepoImpl;
import repository.DBconfig;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.AddQuestionModel;
import model.AddSubjectModel;
import repository.AddQuestionRepo;

public class AddQuestionServiceImpl extends DBconfig  implements AddQuestionService {
	
	AddQuestionRepo addquestionrepo=new AddQuestionRepoImpl() ;

	@Override
	public boolean isAddQuestion(AddQuestionModel model) {
		// TODO Auto-generated method stub
		return  addquestionrepo.isAddQuestion(model);
	}

	@Override
	public Optional<List<AddQuestionModel>> getAllQuestion() {
		// TODO Auto-generated method stub
		return addquestionrepo.getAllQuestion();
	}

	@Override
	public boolean isDeleteQuestion(int question_id) {
		// TODO Auto-generated method stub
		return addquestionrepo.isDeleteQuestion(question_id);
	}

	@Override
	public boolean isUpdateQuestion(AddQuestionModel model) {
		// TODO Auto-generated method stub
		return addquestionrepo.isUpdateQuestion(model);
	}
	
	@Override
	public Optional<List<AddQuestionModel>> getQuestionsByExamId(int exam_id) {

		return addquestionrepo.getQuestionsByExamId(exam_id);
	}
	
}
