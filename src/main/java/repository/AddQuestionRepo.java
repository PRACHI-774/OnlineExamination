package repository;

import java.util.List;
import java.util.Optional;

import model.AddQuestionModel;
import model.AddSubjectModel;

public interface AddQuestionRepo {
	boolean isAddQuestion(AddQuestionModel  model);
	Optional<List<AddQuestionModel>> getAllQuestion();
    public boolean isDeleteQuestion(int question_id);
	public boolean isUpdateQuestion(AddQuestionModel  model);
  
	public Optional<List<AddQuestionModel>> getQuestionsByExamId(int exam_id);
	

}
