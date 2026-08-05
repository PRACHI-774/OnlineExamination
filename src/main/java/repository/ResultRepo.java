package repository;

import java.util.*;

import model.ResultModel;

public interface ResultRepo {
	
	boolean saveResult(ResultModel model);

    List<ResultModel> getAllResults();

}
