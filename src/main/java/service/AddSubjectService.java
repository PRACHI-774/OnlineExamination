package service;
import java.util.*;
import model.AddSubjectModel;

public interface AddSubjectService {
	
	boolean isAddSubject(AddSubjectModel model);
	  public Optional<List<AddSubjectModel>> getAllSubject();
	  public boolean isDeleteSubject(int subject_id);
		public boolean isUpdateSubject(AddSubjectModel model);




}
