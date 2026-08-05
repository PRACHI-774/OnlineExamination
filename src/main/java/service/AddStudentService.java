package service;

import java.util.List;
import java.util.Optional;

import model.AddStudentModel;

public interface AddStudentService
{
  public boolean isAddStudent(AddStudentModel model);
  public Optional<List<AddStudentModel>> getAllStudents();
  public boolean isDeleteStudent(int student_id);
  public boolean isUpdateStudent(AddStudentModel model);
  public Optional<List<AddStudentModel>> getAllSubjects();
}
