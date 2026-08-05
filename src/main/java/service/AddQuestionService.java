package service;

import java.util.List;
import java.util.Optional;

import model.AddQuestionModel;


public interface AddQuestionService {
	  boolean isAddQuestion(AddQuestionModel model);
      public Optional<List <AddQuestionModel>> getAllQuestion();
	  public boolean isDeleteQuestion(int question_id);
	  public boolean isUpdateQuestion(AddQuestionModel model);
	  public Optional<List<AddQuestionModel>> getQuestionsByExamId(int examId);



}
