package repository;

import java.util.*;

import model.AddSubjectModel;

public interface AddSubjectRepo {
	
	boolean isAddSubject(AddSubjectModel model);
	Optional<List<AddSubjectModel>> getAllSubject();
    public boolean isDeleteSubject(int subject_id);
	public boolean isUpdateSubject(AddSubjectModel model);




}
