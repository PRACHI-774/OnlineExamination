package repository;

import java.util.List;
import java.util.Optional;

import model.AddExamModel;

public interface AddExamRepo
{
	public boolean isAddExam(AddExamModel model);

	public Optional<List<AddExamModel>> getAllExam();

	public boolean isDeleteExam(int exam_id);

	public boolean isUpdateExam(AddExamModel model);

	// NEW METHOD
	public Optional<List<AddExamModel>> getAssignedExams(int subject_id);
}