package service;

import java.util.List;
import java.util.Optional;

import model.AddExamModel;
import repository.AddExamRepo;
import repository.AddExamRepoimpl;

public class AddExamServiceimpl implements AddExamService {

    AddExamRepo repo = new AddExamRepoimpl();

    @Override
    public boolean isAddExam(AddExamModel model) {
        return repo.isAddExam(model);
    }

    @Override
    public Optional<List<AddExamModel>> getAllExam() {
        return repo.getAllExam();
    }

    @Override
    public boolean isDeleteExam(int exam_id) {
        return repo.isDeleteExam(exam_id);
    }

    @Override
    public boolean isUpdateExam(AddExamModel model) {
        return repo.isUpdateExam(model);
    }

    @Override
    public Optional<List<AddExamModel>> getAssignedExams(int subject_id) {
        return repo.getAssignedExams(subject_id);
    }
}