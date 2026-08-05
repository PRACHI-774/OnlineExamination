package service;

import java.util.List;
import java.util.Optional;

import model.AddStudentModel;
import repository.AddStudentRepo;
import repository.AddStudentRepoimpl;

public class AddStudentServiceimpl implements AddStudentService {


	AddStudentRepo addstudentrepo=new AddStudentRepoimpl();

	@Override
	public boolean isAddStudent(AddStudentModel model) {
		// TODO Auto-generated method stub
		return addstudentrepo.isAddStudent(model);
	}

	@Override
	public Optional<List<AddStudentModel>> getAllStudents() {

		return addstudentrepo.getAllStudents();
	}

	@Override
	public boolean isDeleteStudent(int student_id) {
		// TODO Auto-generated method stub
		return addstudentrepo.isDeleteStudent(student_id);
	}

	@Override
	public boolean isUpdateStudent(AddStudentModel model) {
		// TODO Auto-generated method stub
		return addstudentrepo.isUpdateStudent(model);
	}
	@Override
	public Optional<List<AddStudentModel>> getAllSubjects()
	{
		return addstudentrepo.getAllSubjects();
	}


	}


