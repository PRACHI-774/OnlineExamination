package service;

import model.AddSubjectModel;
import repository.AddSubjectRepo;
import java.util.*;
import repository.AddSubjectRepoImpl;

public class AddSubjectServiceImpl  implements AddSubjectService {

	AddSubjectRepo addsubjectrepo= new AddSubjectRepoImpl();

	@Override
	public boolean isAddSubject(AddSubjectModel model) {
		// TODO Auto-generated method stub
		return  addsubjectrepo.isAddSubject(model);

	}

	public Optional<List<AddSubjectModel>> getAllSubject() {
		// TODO Auto-generated method stub
		return addsubjectrepo.getAllSubject();
	}

	@Override
	public boolean isDeleteSubject(int subject_id) {
		// TODO Auto-generated method stub
		return addsubjectrepo.isDeleteSubject(subject_id);
	}

	@Override
	public boolean isUpdateSubject(AddSubjectModel model) {
		// TODO Auto-generated method stub
		return addsubjectrepo.isUpdateSubject(model);
	}
}